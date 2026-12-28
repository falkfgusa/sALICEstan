package com.edgerunners.sandevistan.client.render;

import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;

public class TintedBufferSource implements MultiBufferSource {

    private final MultiBufferSource delegate;
    private final float r;
    private final float g;
    private final float b;
    private final float a;

    public TintedBufferSource(MultiBufferSource delegate, float r, float g, float b, float a) {
        this.delegate = delegate;
        this.r = r;
        this.g = g;
        this.b = b;
        this.a = a;
    }

    @Override
    public VertexConsumer getBuffer(RenderType renderType) {
        return new TintedVertexConsumer(delegate.getBuffer(renderType));
    }

    private final class TintedVertexConsumer implements VertexConsumer {

        private final VertexConsumer inner;

        private TintedVertexConsumer(VertexConsumer inner) {
            this.inner = inner;
        }

        @Override
        public VertexConsumer vertex(double x, double y, double z) {
            inner.vertex(x, y, z);
            return this;
        }

        @Override
        public VertexConsumer color(int red, int green, int blue, int alpha) {
            inner.color((int) (red * r), (int) (green * g), (int) (blue * b), (int) (alpha * a));
            return this;
        }

        @Override
        public VertexConsumer uv(float u, float v) {
            inner.uv(u, v);
            return this;
        }

        @Override
        public VertexConsumer overlayCoords(int uv) {
            inner.overlayCoords(uv);
            return this;
        }

        @Override
        public VertexConsumer overlayCoords(int u, int v) {
            inner.overlayCoords(u, v);
            return this;
        }

        @Override
        public VertexConsumer uv2(int u, int v) {
            inner.uv2(u, v);
            return this;
        }

        @Override
        public VertexConsumer normal(float x, float y, float z) {
            inner.normal(x, y, z);
            return this;
        }

        @Override
        public VertexConsumer defaultColor(int red, int green, int blue, int alpha) {
            inner.defaultColor(red, green, blue, alpha);
            return this;
        }

        @Override
        public void unsetDefaultColor() {
            inner.unsetDefaultColor();
        }

        @Override
        public void endVertex() {
            inner.endVertex();
        }
    }
}
