// Made with Blockbench 4.10.4
// Exported for Minecraft version 1.17+ for Yarn
// Paste this class into your mod and generate all required imports

package com.example.mod;
   
public class mossfin extends EntityModel<Entity> {
	private final ModelPart head;
	private final ModelPart body;
	private final ModelPart tail;
	private final ModelPart right_fin;
	private final ModelPart left_fin;
	public mossfin(ModelPart root) {
		this.head = root.getChild("head");
		this.body = root.getChild("body");
		this.tail = root.getChild("tail");
		this.right_fin = root.getChild("right_fin");
		this.left_fin = root.getChild("left_fin");
	}
	public static TexturedModelData getTexturedModelData() {
		ModelData modelData = new ModelData();
		ModelPartData modelPartData = modelData.getRoot();
		ModelPartData head = modelPartData.addChild("head", ModelPartBuilder.create().uv(0, 12).cuboid(-4.0F, 2.0F, -2.0F, 2.0F, 3.0F, 5.0F, new Dilation(0.0F))
		.uv(0, 3).cuboid(-3.0F, 1.0F, 0.0F, 0.0F, 1.0F, 3.0F, new Dilation(0.0F)), ModelTransform.pivot(3.0F, 19.0F, -4.0F));

		ModelPartData body = modelPartData.addChild("body", ModelPartBuilder.create().uv(6, 3).cuboid(0.0F, -2.1036F, -0.125F, 0.0F, 1.0F, 3.0F, new Dilation(0.0F))
		.uv(14, 12).cuboid(-1.0F, -1.1036F, -0.125F, 2.0F, 3.0F, 4.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 22.1036F, -0.875F));

		ModelPartData cube_r1 = body.addChild("cube_r1", ModelPartBuilder.create().uv(9, 6).cuboid(-2.0F, 0.0F, -0.5F, 2.0F, 0.0F, 5.0F, new Dilation(0.0F)), ModelTransform.of(-1.0F, 1.8964F, 2.375F, 0.0F, 0.0F, -0.7854F));

		ModelPartData cube_r2 = body.addChild("cube_r2", ModelPartBuilder.create().uv(9, 11).cuboid(0.0F, 0.0F, -0.5F, 2.0F, 0.0F, 5.0F, new Dilation(0.0F)), ModelTransform.of(1.0F, 1.8964F, 2.375F, 0.0F, 0.0F, 0.7854F));

		ModelPartData tail = modelPartData.addChild("tail", ModelPartBuilder.create().uv(0, 0).cuboid(0.0F, -2.5F, 0.0F, 0.0F, 5.0F, 7.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 22.5F, 3.0F));

		ModelPartData right_fin = modelPartData.addChild("right_fin", ModelPartBuilder.create().uv(6, 0).cuboid(0.0F, 0.0F, -2.0F, 3.0F, 0.0F, 6.0F, new Dilation(0.0F)), ModelTransform.pivot(1.0F, 24.0F, -3.0F));

		ModelPartData left_fin = modelPartData.addChild("left_fin", ModelPartBuilder.create().uv(0, 0).cuboid(-3.0F, 0.0F, -2.0F, 3.0F, 0.0F, 6.0F, new Dilation(0.0F)), ModelTransform.pivot(-1.0F, 24.0F, -3.0F));
		return TexturedModelData.of(modelData, 32, 32);
	}
	@Override
	public void setAngles(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
	}
	@Override
	public void render(MatrixStack matrices, VertexConsumer vertexConsumer, int light, int overlay, float red, float green, float blue, float alpha) {
		head.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		body.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		tail.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		right_fin.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		left_fin.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
	}
}