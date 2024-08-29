// Made with Blockbench 4.10.4
// Exported for Minecraft version 1.17+ for Yarn
// Paste this class into your mod and generate all required imports

package com.example.mod;
   
public class rainbow_trout extends EntityModel<Entity> {
	private final ModelPart head;
	private final ModelPart left_fin;
	private final ModelPart right_fin;
	private final ModelPart back;
	private final ModelPart tail;
	private final ModelPart tail2;
	public rainbow_trout(ModelPart root) {
		this.head = root.getChild("head");
		this.left_fin = root.getChild("left_fin");
		this.right_fin = root.getChild("right_fin");
		this.back = root.getChild("back");
		this.tail = root.getChild("tail");
		this.tail2 = root.getChild("tail2");
	}
	public static TexturedModelData getTexturedModelData() {
		ModelData modelData = new ModelData();
		ModelPartData modelPartData = modelData.getRoot();
		ModelPartData head = modelPartData.addChild("head", ModelPartBuilder.create().uv(10, 0).cuboid(-1.0F, -1.0F, 5.0F, 2.0F, 3.0F, 3.0F, new Dilation(0.0F))
		.uv(1, 17).cuboid(-1.0F, -2.0F, 0.0F, 2.0F, 4.0F, 5.0F, new Dilation(0.0F))
		.uv(0, 8).cuboid(0.0F, -5.0F, -1.0F, 0.0F, 3.0F, 4.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 22.0F, -2.0F, 0.0F, 3.1416F, 0.0F));

		ModelPartData left_fin = head.addChild("left_fin", ModelPartBuilder.create().uv(5, 0).cuboid(0.0F, 0.0F, -1.0F, 2.0F, 0.0F, 2.0F, new Dilation(0.0F)), ModelTransform.pivot(1.0F, 2.0F, 4.0F));

		ModelPartData right_fin = head.addChild("right_fin", ModelPartBuilder.create().uv(15, 0).cuboid(-2.0F, 0.0F, -1.0F, 2.0F, 0.0F, 2.0F, new Dilation(0.0F)), ModelTransform.pivot(-1.0F, 2.0F, 4.0F));

		ModelPartData back = modelPartData.addChild("back", ModelPartBuilder.create().uv(9, 7).cuboid(-1.0F, -2.0F, -5.0F, 2.0F, 4.0F, 5.0F, new Dilation(0.0F))
		.uv(10, 14).cuboid(0.0F, 2.0F, -2.0F, 0.0F, 2.0F, 2.0F, new Dilation(0.0F))
		.uv(0, 12).cuboid(0.0F, 1.0F, -6.0F, 0.0F, 3.0F, 3.0F, new Dilation(0.0F))
		.uv(0, 3).cuboid(0.0F, -3.0F, -5.0F, 0.0F, 1.0F, 3.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 22.0F, -2.0F, 0.0F, 3.1416F, 0.0F));

		ModelPartData tail = back.addChild("tail", ModelPartBuilder.create().uv(0, 0).cuboid(-1.0F, -1.0F, -1.0F, 2.0F, 3.0F, 3.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, -1.0F, -7.0F));

		ModelPartData tail2 = modelPartData.addChild("tail2", ModelPartBuilder.create().uv(0, 3).cuboid(0.0F, -2.5F, -4.0F, 0.0F, 5.0F, 4.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 21.5F, 6.0F, 0.0F, 3.1416F, 0.0F));
		return TexturedModelData.of(modelData, 32, 32);
	}
	@Override
	public void setAngles(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
	}
	@Override
	public void render(MatrixStack matrices, VertexConsumer vertexConsumer, int light, int overlay, float red, float green, float blue, float alpha) {
		head.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		back.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		tail2.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
	}
}