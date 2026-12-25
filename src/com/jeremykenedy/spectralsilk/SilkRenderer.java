package com.jeremykenedy.spectralsilk;

import static android.opengl.GLES20.*;

import android.content.Context;
import android.opengl.GLSurfaceView;
import java.io.*;
import java.nio.*;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

final class SilkRenderer implements GLSurfaceView.Renderer {
  private final Context context;
  private final SilkOptions options;
  volatile float seconds;
  private int program, width, height;
  private FloatBuffer vertices;
  private static final int COLS = 180, ROWS = 52;
  private ShortBuffer strip;

  SilkRenderer(Context context, SilkOptions options) {
    this.context = context;
    this.options = options;
  }

  private int shader(int type, String file) {
    try (InputStream stream = context.getAssets().open(file)) {
      ByteArrayOutputStream bytes = new ByteArrayOutputStream();
      byte[] chunk = new byte[4096];
      for (int n; (n = stream.read(chunk)) != -1; ) bytes.write(chunk, 0, n);
      int shader = glCreateShader(type);
      glShaderSource(shader, bytes.toString("UTF-8"));
      glCompileShader(shader);
      int[] status = new int[1];
      glGetShaderiv(shader, GL_COMPILE_STATUS, status, 0);
      if (status[0] == 0) throw new IllegalStateException(file + " " + glGetShaderInfoLog(shader));
      return shader;
    } catch (IOException e) {
      throw new IllegalStateException(file, e);
    }
  }

  private int link(String fragment) {
    int p = glCreateProgram();
    int vs = shader(GL_VERTEX_SHADER, "scene.vert"), fs = shader(GL_FRAGMENT_SHADER, fragment);
    glAttachShader(p, vs);
    glAttachShader(p, fs);
    glBindAttribLocation(p, 0, "grid");
    glLinkProgram(p);
    glDeleteShader(vs);
    glDeleteShader(fs);
    int[] status = new int[1];
    glGetProgramiv(p, GL_LINK_STATUS, status, 0);
    if (status[0] == 0) throw new IllegalStateException(glGetProgramInfoLog(p));
    glUseProgram(p);
    glUniform1f(glGetUniformLocation(p, "intensity"), options.brightness);
    glUniform1f(glGetUniformLocation(p, "density"), options.density);
    glUniform1f(glGetUniformLocation(p, "palette"), options.palette);
    return p;
  }

  @Override
  public void onSurfaceCreated(GL10 gl, EGLConfig config) {
    program = link("scene.frag");
    glEnableVertexAttribArray(0);
    glClearColor(.003f, .005f, .014f, 1);
    vertices =
        ByteBuffer.allocateDirect((COLS + 1) * (ROWS + 1) * 8)
            .order(ByteOrder.nativeOrder())
            .asFloatBuffer();
    strip =
        ByteBuffer.allocateDirect(((COLS + 1) * 2 + 2) * ROWS * 2)
            .order(ByteOrder.nativeOrder())
            .asShortBuffer();
    for (int y = 0; y <= ROWS; y++) {
      for (int x = 0; x <= COLS; x++) {
        vertices.put((float) x / COLS).put((float) y / ROWS);
        if (y < ROWS) {
          short k = (short) (y * (COLS + 1) + x);
          if (x == 0) strip.put(k);
          strip.put(k).put((short) (k + COLS + 1));
          if (x == COLS) strip.put((short) (k + COLS + 1));
        }
      }
    }
    strip.flip();
    vertices.flip();
    glEnable(GL_DEPTH_TEST);
    glDepthFunc(GL_LEQUAL);
    glEnable(GL_BLEND);
    glBlendFunc(GL_ONE, GL_ONE_MINUS_SRC_ALPHA);
  }

  @Override
  public void onSurfaceChanged(GL10 gl, int w, int h) {
    width = w;
    height = h;
    glViewport(0, 0, w, h);
    glUseProgram(program);
    glUniform1f(glGetUniformLocation(program, "aspect"), (float) w / h);
  }

  @Override
  public void onDrawFrame(GL10 gl) {
    float t = seconds * options.speed;
    glClear(GL_COLOR_BUFFER_BIT | GL_DEPTH_BUFFER_BIT);
    glUseProgram(program);
    glUniform1f(glGetUniformLocation(program, "time"), t);
    glVertexAttribPointer(0, 2, GL_FLOAT, false, 0, vertices);
    glDrawElements(GL_TRIANGLE_STRIP, strip.limit(), GL_UNSIGNED_SHORT, strip);
  }
}
