// Made with Blockbench 4.10.4
// Exported for Minecraft version 1.17+ for Yarn
// Paste this class into your mod and generate all required imports

package com.example.mod;
   
public class crescentfish extends EntityModel<Entity> {
	private final ModelPart bb_main;
	public crescentfish(ModelPart root) {
		this.bb_main = root.getChild("bb_main");
	}
	public static TexturedModelData getTexturedModelData() {
		ModelData modelData = new ModelData();
		ModelPartData modelPartData = modelData.getRoot();
		ModelPartData bb_main = modelPartData.addChild("bb_main", ModelPartBuilder.create().uv(0, 0).cuboid(-1.0F, -8.0F, -4.0F, 3.0F, 6.0F, 4.0F, new Dilation(0.0F))
		.uv(16, 5).cuboid(-0.5F, -2.0F, -3.0F, 2.0F, 2.0F, 5.0F, new Dilation(0.0F))
		.uv(7, 11).cuboid(-0.5F, -10.0F, -3.0F, 2.0F, 2.0F, 5.0F, new Dilation(0.0F))
		.uv(0, 15).cuboid(0.5F, -8.0F, 0.0F, 0.0F, 6.0F, 1.0F, new Dilation(0.0F))
		.uv(0, 7).cuboid(0.5F, -2.0F, -1.0F, 0.0F, 3.0F, 6.0F, new Dilation(0.0F))
		.uv(0, 4).cuboid(0.5F, -11.0F, -1.0F, 0.0F, 3.0F, 6.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 24.0F, 0.0F));

		ModelPartData cube_r1 = bb_main.addChild("cube_r1", ModelPartBuilder.create().uv(9, 0).cuboid(-3.0F, 0.0F, -1.0F, 3.0F, 0.0F, 5.0F, new Dilation(0.0F)), ModelTransform.of(-1.0F, -5.0F, -2.0F, 0.0F, 0.0F, -0.6109F));

		ModelPartData cube_r2 = bb_main.addChild("cube_r2", ModelPartBuilder.create().uv(9, 5).cuboid(0.0F, 0.0F, -1.0F, 3.0F, 0.0F, 5.0F, new Dilation(0.0F)), ModelTransform.of(2.0F, -5.0F, -2.0F, 0.0F, 0.0F, 0.6109F));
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