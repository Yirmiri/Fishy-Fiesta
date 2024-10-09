// Made with Blockbench 4.10.4
// Exported for Minecraft version 1.17+ for Yarn
// Paste this class into your mod and generate all required imports

package com.example.mod;
   
public class oculfin extends EntityModel<Entity> {
	private final ModelPart tail;
	private final ModelPart eyes;
	public oculfin(ModelPart root) {
		this.tail = root.getChild("tail");
		this.eyes = root.getChild("eyes");
	}
	public static TexturedModelData getTexturedModelData() {
		ModelData modelData = new ModelData();
		ModelPartData modelPartData = modelData.getRoot();
		ModelPartData tail = modelPartData.addChild("tail", ModelPartBuilder.create().uv(0, -12).cuboid(0.0F, -8.75F, -3.25F, 0.0F, 12.0F, 12.0F, new Dilation(0.0F)), ModelTransform.pivot(-0.5F, 18.75F, 4.25F));

		ModelPartData eyes = modelPartData.addChild("eyes", ModelPartBuilder.create().uv(10, 16).cuboid(-3.0F, -6.0F, -3.0F, 3.0F, 8.0F, 8.0F, new Dilation(0.0F))
		.uv(0, 24).cuboid(-4.0F, -4.0F, -1.0F, 1.0F, 4.0F, 4.0F, new Dilation(0.0F))
		.uv(0, 16).cuboid(0.0F, -4.0F, -1.0F, 1.0F, 4.0F, 4.0F, new Dilation(0.0F))
		.uv(0, 24).cuboid(1.1F, -3.0F, 0.0F, 0.0F, 2.0F, 2.0F, new Dilation(0.0F))
		.uv(0, 16).cuboid(-4.1F, -3.0F, 0.0F, 0.0F, 2.0F, 2.0F, new Dilation(0.0F)), ModelTransform.pivot(1.0F, 22.0F, 2.0F));
		return TexturedModelData.of(modelData, 32, 32);
	}
	@Override
	public void setAngles(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
	}
	@Override
	public void render(MatrixStack matrices, VertexConsumer vertexConsumer, int light, int overlay, float red, float green, float blue, float alpha) {
		tail.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		eyes.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
	}
}