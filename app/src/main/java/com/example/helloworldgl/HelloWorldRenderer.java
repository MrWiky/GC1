package com.example.helloworldgl;

import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

import android.opengl.GLSurfaceView;

public class HelloWorldRenderer implements GLSurfaceView.Renderer {

    private float[][] colors = {
            {1f, 0f, 0f, 1f}, // roșu
            {0f, 1f, 0f, 1f}, // verde
            {0f, 0f, 1f, 1f}, // albastru
            {1f, 1f, 0f, 1f}, // galben
            {1f, 0f, 1f, 1f}  // mov
    };

    private int colorIndex = 0;
    private long lastTime = 0;

    @Override
    public void onSurfaceCreated(GL10 gl, EGLConfig config) {
        lastTime = System.currentTimeMillis();
    }

    @Override
    public void onSurfaceChanged(GL10 gl, int width, int height) {
        gl.glViewport(0, 0, width, height);
    }

    @Override
    public void onDrawFrame(GL10 gl) {

        // verificăm timpul
        long currentTime = System.currentTimeMillis();

        if (currentTime - lastTime >= 2000) { // 2000 ms = 2 sec
            colorIndex = (colorIndex + 1) % colors.length;
            lastTime = currentTime;
        }

        float[] c = colors[colorIndex];

        gl.glClearColor(c[0], c[1], c[2], c[3]);
        gl.glClear(GL10.GL_COLOR_BUFFER_BIT | GL10.GL_DEPTH_BUFFER_BIT);
    }
}