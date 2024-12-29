// Made with Blockbench 4.11.2
// Exported for Minecraft version 1.17+ for Yarn
// Paste this class into your mod and generate all required imports

package com.example.mod;
   
public class razorback extends EntityModel<Entity> {
	private final ModelPart head;
	private final ModelPart right_fin;
	private final ModelPart left_fin;
	private final ModelPart body;
	private final ModelPart tail;
	public razorback(ModelPart root) {
		this.head = root.getChild("head");
		this.right_fin = root.getChild("right_fin");
		this.left_fin = root.getChild("left_fin");
		this.body = root.getChild("body");
		this.tail = root.getChild("tail");
	}
	public static TexturedModelData getTexturedModelData() {
		ModelData modelData = new ModelData();
		ModelPartData modelPartData = modelData.getRoot();
		ModelPartData head = modelPartData.addChild("head", ModelPartBuilder.create().uv(0, 11).cuboid(-1.5F, -2.0F, -7.0F, 3.0F, 4.0F, 7.0F, new Dilation(0.0F))
		.uv(16, 18).cuboid(-1.0F, -4.0F, -4.0F, 2.0F, 2.0F, 4.0F, new Dilation(0.0F)), ModelTransform.pivot(-0.5F, 22.0F, -1.0F));

		ModelPartData right_fin = head.addChild("right_fin", ModelPartBuilder.create().uv(9, 14).cuboid(-3.0F, 0.0F, -1.0F, 3.0F, 0.0F, 4.0F, new Dilation(0.0F)), ModelTransform.pivot(-1.5F, 2.0F, -3.0F));

		ModelPartData left_fin = head.addChild("left_fin", ModelPartBuilder.create().uv(15, 14).cuboid(0.0F, 0.0F, -1.0F, 3.0F, 0.0F, 4.0F, new Dilation(0.0F)), ModelTransform.pivot(1.5F, 2.0F, -3.0F));

		ModelPartData body = modelPartData.addChild("body", ModelPartBuilder.create().uv(0, 0).cuboid(-1.25F, -1.5F, -4.0F, 3.0F, 4.0F, 7.0F, new Dilation(0.0F))
		.uv(6, 23).cuboid(-0.75F, -3.5F, -4.0F, 2.0F, 2.0F, 4.0F, new Dilation(0.0F))
		.uv(13, 5).cuboid(0.25F, -4.5F, -3.0F, 0.0F, 3.0F, 6.0F, new Dilation(0.0F)), ModelTransform.pivot(-0.75F, 21.5F, 3.0F));

		ModelPartData cube_r1 = body.addChild("cube_r1", ModelPartBuilder.create().uv(0, 0).cuboid(-2.0F, 0.0F, -1.0F, 2.0F, 0.0F, 2.0F, new Dilation(0.0F)), ModelTransform.of(-1.25F, 2.5F, 1.0F, 0.0F, 0.0F, -0.7854F));

		ModelPartData cube_r2 = body.addChild("cube_r2", ModelPartBuilder.create().uv(0, 5).cuboid(0.0F, 0.0F, -1.0F, 2.0F, 0.0F, 2.0F, new Dilation(0.0F)), ModelTransform.of(1.75F, 2.5F, 1.0F, 0.0F, 0.0F, 0.7854F));

		ModelPartData tail = modelPartData.addChild("tail", ModelPartBuilder.create().uv(0, 17).cuboid(0.0F, -2.5F, 4.0F, 0.0F, 5.0F, 5.0F, new Dilation(0.0F))
		.uv(13, 0).cuboid(-1.5F, -1.5F, 0.0F, 3.0F, 3.0F, 4.0F, new Dilation(0.0F))
		.uv(0, 0).cuboid(0.0F, 1.5F, 0.0F, 0.0F, 2.0F, 3.0F, new Dilation(0.0F)), ModelTransform.pivot(-0.5F, 21.5F, 6.0F));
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
	}
}