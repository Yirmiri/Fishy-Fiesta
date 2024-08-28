// Made with Blockbench 4.10.4
// Exported for Minecraft version 1.17+ for Yarn
// Paste this class into your mod and generate all required imports

package com.example.mod;
   
public class crownfish extends EntityModel<Entity> {
	private final ModelPart bb_main;
	public crownfish(ModelPart root) {
		this.bb_main = root.getChild("bb_main");
	}
	public static TexturedModelData getTexturedModelData() {
		ModelData modelData = new ModelData();
		ModelPartData modelPartData = modelData.getRoot();
		ModelPartData bb_main = modelPartData.addChild("bb_main", ModelPartBuilder.create().uv(0, 0).cuboid(-2.0F, -9.0F, -6.0F, 3.0F, 4.0F, 6.0F, new Dilation(0.0F))
		.uv(0, 10).cuboid(-2.0F, -9.0F, 0.0F, 3.0F, 4.0F, 5.0F, new Dilation(0.0F))
		.uv(9, 3).cuboid(1.0F, -5.0F, -4.0F, 3.0F, 0.0F, 3.0F, new Dilation(0.0F))
		.uv(9, 0).cuboid(-5.0F, -5.0F, -4.0F, 3.0F, 0.0F, 3.0F, new Dilation(0.0F))
		.uv(11, 6).cuboid(-0.5F, -10.0F, 5.0F, 0.0F, 4.0F, 5.0F, new Dilation(0.0F))
		.uv(11, 4).cuboid(-0.5F, -10.0F, -4.0F, 0.0F, 1.0F, 6.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 24.0F, 0.0F));

		ModelPartData cube_r1 = bb_main.addChild("cube_r1", ModelPartBuilder.create().uv(0, 0).cuboid(0.0F, 0.0F, -1.0F, 2.0F, 0.0F, 2.0F, new Dilation(0.0F)), ModelTransform.of(1.0F, -5.0F, 3.0F, 0.0F, 0.0F, 0.7854F));

		ModelPartData cube_r2 = bb_main.addChild("cube_r2", ModelPartBuilder.create().uv(14, 15).cuboid(-2.0F, 0.0F, -1.0F, 2.0F, 0.0F, 2.0F, new Dilation(0.0F)), ModelTransform.of(-2.0F, -5.0F, 3.0F, 0.0F, 0.0F, -0.7854F));

		ModelPartData cube_r3 = bb_main.addChild("cube_r3", ModelPartBuilder.create().uv(0, 0).cuboid(0.0F, -1.5F, -1.5F, 0.0F, 2.0F, 3.0F, new Dilation(0.0F)), ModelTransform.of(-0.5F, -9.0F, -6.0F, 0.9553F, -0.5236F, -0.6155F));

		ModelPartData cube_r4 = bb_main.addChild("cube_r4", ModelPartBuilder.create().uv(0, 16).cuboid(0.0F, -1.5F, -1.5F, 0.0F, 2.0F, 3.0F, new Dilation(0.0F)), ModelTransform.of(-0.5F, -9.0F, -6.0F, 0.9553F, 0.5236F, 0.6155F));
		return TexturedModelData.of(modelData, 32, 32);
	}
	@Override
	public void setAngles(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
	}
	@Override
	public void render(MatrixStack matrices, VertexConsumer vertexConsumer, int light, int overlay, float red, float green, float blue, float alpha) {
		bb_main.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
	}
}