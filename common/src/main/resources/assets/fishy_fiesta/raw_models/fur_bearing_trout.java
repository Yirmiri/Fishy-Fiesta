// Made with Blockbench 4.10.4
// Exported for Minecraft version 1.17+ for Yarn
// Paste this class into your mod and generate all required imports

package com.example.mod;
   
public class fur_bearing_trout extends EntityModel<Entity> {
	private final ModelPart body;
	private final ModelPart back;
	private final ModelPart tail;
	private final ModelPart head;
	private final ModelPart right_fin;
	private final ModelPart left_fin;
	public fur_bearing_trout(ModelPart root) {
		this.body = root.getChild("body");
		this.back = root.getChild("back");
		this.tail = root.getChild("tail");
		this.head = root.getChild("head");
		this.right_fin = root.getChild("right_fin");
		this.left_fin = root.getChild("left_fin");
	}
	public static TexturedModelData getTexturedModelData() {
		ModelData modelData = new ModelData();
		ModelPartData modelPartData = modelData.getRoot();
		ModelPartData body = modelPartData.addChild("body", ModelPartBuilder.create().uv(0, 9).cuboid(-4.0F, -4.0F, -6.0F, 3.0F, 4.0F, 5.0F, new Dilation(0.0F))
		.uv(0, 0).cuboid(-4.0F, -4.0F, -5.9F, 3.0F, 4.0F, 5.0F, new Dilation(0.15F))
		.uv(20, 18).cuboid(-2.5F, -7.0F, -7.0F, 0.0F, 3.0F, 4.0F, new Dilation(0.0F)), ModelTransform.of(-2.0F, 22.0F, -5.0F, 0.0F, 3.1416F, 0.0F));

		ModelPartData back = body.addChild("back", ModelPartBuilder.create().uv(11, 4).cuboid(-1.0F, -4.0F, 8.0F, 3.0F, 4.0F, 5.0F, new Dilation(0.0F))
		.uv(11, 13).cuboid(-1.0F, -4.0F, 7.8F, 3.0F, 4.0F, 5.0F, new Dilation(0.15F))
		.uv(0, 0).cuboid(0.5F, 0.0F, 11.0F, 0.0F, 2.0F, 2.0F, new Dilation(0.0F))
		.uv(0, 21).cuboid(0.5F, -1.0F, 6.0F, 0.0F, 3.0F, 4.0F, new Dilation(0.0F))
		.uv(11, 0).cuboid(0.5F, -5.0F, 8.0F, 0.0F, 1.0F, 3.0F, new Dilation(0.0F)), ModelTransform.pivot(-3.0F, 0.0F, -19.0F));

		ModelPartData tail = back.addChild("tail", ModelPartBuilder.create().uv(12, 18).cuboid(-0.5F, -4.0F, -5.0F, 0.0F, 5.0F, 4.0F, new Dilation(0.0F))
		.uv(22, 0).cuboid(-2.0F, -3.0F, -1.0F, 3.0F, 3.0F, 3.0F, new Dilation(0.0F)), ModelTransform.pivot(1.0F, -1.0F, 6.0F));

		ModelPartData head = body.addChild("head", ModelPartBuilder.create().uv(0, 19).cuboid(-2.0F, -3.0F, -3.0F, 3.0F, 3.0F, 3.0F, new Dilation(0.0F)), ModelTransform.pivot(-2.0F, 0.0F, 2.0F));

		ModelPartData right_fin = body.addChild("right_fin", ModelPartBuilder.create().uv(14, 0).cuboid(-3.0F, 0.0F, -4.0F, 3.0F, 0.0F, 3.0F, new Dilation(0.0F)), ModelTransform.pivot(-4.0F, 0.0F, 0.0F));

		ModelPartData left_fin = body.addChild("left_fin", ModelPartBuilder.create().uv(8, 0).cuboid(-1.0F, 0.0F, -4.0F, 3.0F, 0.0F, 3.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 0.0F, 0.0F));
		return TexturedModelData.of(modelData, 64, 64);
	}
	@Override
	public void setAngles(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
	}
	@Override
	public void render(MatrixStack matrices, VertexConsumer vertexConsumer, int light, int overlay, float red, float green, float blue, float alpha) {
		body.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
	}
}