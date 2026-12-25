precision highp float;
attribute vec2 grid;
uniform float time,aspect;
varying vec2 uv;
varying vec3 position,normal;

vec3 surface(vec2 q){
    float u=q.x*2.-1.,v=q.y*2.-1.;
    float t=time*.19;
    float twist=1.24*sin(u*3.65+t)+.47*sin(u*5.6-t*.63);
    float a=twist+v*.71;
    float width=1.69+.28*cos(u*3.25+t*.41);
    float y=.96*sin(u*3.2-t*.71)+.21*sin(u*6.1+t*.51);
    float z=.74*cos(u*2.4+t*.59);
    float fold=.13*sin(v*11.2+u*3.2-t*.91)*(1.-v*v);
    return vec3(u*7.25,y+v*width*cos(a),z+v*width*sin(a)+fold);
}
void main(){
    vec3 p=surface(grid);
    vec3 du=surface(grid+vec2(.001,0.))-p;
    vec3 dv=surface(grid+vec2(0.,.001))-p;
    normal=normalize(cross(du,dv));
    position=p;
    uv=grid;
    float depth=6.5-p.z;
    gl_Position=vec4(p.x*2.52/aspect,p.y*2.52,1.25*depth-6.75,depth);
}
