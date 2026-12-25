#extension GL_OES_standard_derivatives : enable
precision highp float;
uniform float time,intensity,palette,density;
varying vec2 uv;
varying vec3 position,normal;
vec3 spectrum(float x){
    vec3 a=vec3(.095,.012,.73),b=vec3(.98,.045,.39),c=vec3(.35,.8,1.);
    if(palette>.5){
        a=vec3(.02,.045,.58);b=vec3(.005,.76,.91);c=vec3(.78,.98,1.);
    }
    if(palette>1.5){
        a=vec3(.55,.014,.082);b=vec3(1.,.25,.025);c=vec3(1.,.89,.58);
    }
    return mix(mix(a,b,smoothstep(.015,.62,x)),c,smoothstep(.58,1.,x));
}
void main(){
    float t=time*.19;
    vec3 eye=normalize(vec3(0.,0.,6.5)-position);
    vec3 n=normalize(normal);
    if(dot(n,eye)<0.) n=-n;
    float warp=uv.y*(110.+density*45.)+.12*sin(uv.x*15.+t);
    float blur=smoothstep(.23,.58,fwidth(warp));
    float d=abs(fract(warp)-.5);
    float core=mix(1.-smoothstep(.035,.31,d),.345,blur);
    float strand=floor(warp);
    float individual=mix(.74+.26*sin(strand*2.39996),.75,blur);
    float pulse=pow(.5+.5*sin(uv.x*12.-t*1.62+uv.y*4.8),5.);
    float wave=.5+.5*sin(uv.x*4.+uv.y*3.+t*.27);
    vec3 key=normalize(vec3(-.6,.85,1.6));
    float diffuse=max(dot(n,key),0.);
    float spec=pow(max(dot(n,normalize(key+eye)),0.),48.);
    float rim=pow(1.-clamp(dot(n,eye),0.,1.),3.);
    vec3 base=spectrum(.42+.36*sin(uv.y*5.9+uv.x*3.1-t*.49)+.23*wave);
    float weave=.91+.09*sin(uv.x*743.+strand*1.8);
    float body=(.049+.28*core)*(.43+.57*diffuse);
    float beam=(core*.82+.18)*individual*weave*(.15+1.3*pulse)*(.36+.64*diffuse);
    float sheen=pow(.5+.5*cos(uv.y*21.-uv.x*4.+t*1.8),12.);
    vec3 color=base*(body+beam+.63*rim+sheen*(.10+.24*core));
    color+=spectrum(.98)*(spec*(.21+.94*core)+rim*.24);
    float alpha=smoothstep(0.,.08,min(uv.y,1.-uv.y));
    color=pow(1.-exp(-color*intensity*1.6),vec3(.81));
    gl_FragColor=vec4(color*alpha,alpha);
}
