// Made with Blockbench 4.10.4
// Exported for Minecraft version 1.17+ for Yarn
// Paste this class into your mod and generate all required imports

package com.example.mod;
   
public class crownfish extends EntityModel<Entity> {
	private final ModelPart body;
	private final ModelPart bottom_right_fin;
	private final ModelPart bottom_left_fin;
	private final ModelPart tail;
	private final ModelPart head;
	private final ModelPart left_fin;
	private final ModelPart right_fin;
	private final ModelPart top_fin_head;
	private final ModelPart top_fin_body;
	public crownfish(ModelPart root) {
		this.body = root.getChild("body");
		this.bottom_right_fin = root.getChild("bottom_right_fin");
		this.bottom_left_fin = root.getChild("bottom_left_fin");
		this.tail = root.getChild("tail");
		this.head = root.getChild("head");
		this.left_fin = root.getChild("left_fin");
		this.right_fin = root.getChild("right_fin");
		this.top_fin_head = root.getChild("top_fin_head");
		this.top_fin_body = root.getChild("top_fin_body");
	}
	public static TexturedModelData getTexturedModelData() {
		ModelData modelData = new ModelData();
		ModelPartData modelPartData = modelData.getRoot();
		ModelPartData body = modelPartData.addChild("body", ModelPartBuilder.create().uv(0, 10).cuboid(-2.0F, -2.0F, 0.0F, 3.0F, 4.0F, 5.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 22.0F, 0.0F));

		ModelPartData bottom_right_fin = body.addChild("bottom_right_fin", ModelPartBuilder.create(), ModelTransform.pivot(0.0F, 2.0F, 0.0F));

		ModelPartData cube_r1 = bottom_right_fin.addChild("cube_r1", ModelPartBuilder.create().uv(0, 0).cuboid(0.0F, 0.0F, -1.0F, 2.0F, 0.0F, 2.0F, new Dilation(0.0F)), ModelTransform.of(1.0F, 0.0F, 3.0F, 0.0F, 0.0F, 0.7854F));

		ModelPartData bottom_left_fin = body.addChild("bottom_left_fin", ModelPartBuilder.create(), ModelTransform.pivot(0.0F, 2.0F, 0.0F));

		ModelPartData cube_r2 = bottom_left_fin.addChild("cube_r2", ModelPartBuilder.create().uv(14, 15).cuboid(-2.0F, 0.0F, -1.0F, 2.0F, 0.0F, 2.0F, new Dilation(0.0F)), ModelTransform.of(-2.0F, 0.0F, 3.0F, 0.0F, 0.0F, -0.7854F));

		ModelPartData tail = modelPartData.addChild("tail", ModelPartBuilder.create().uv(11, 6).cuboid(0.0F, -3.0F, 0.0F, 0.0F, 4.0F, 5.0F, new Dilation(0.0F)), ModelTransform.pivot(-0.5F, 22.0F, 5.0F));

		ModelPartData head = modelPartData.addChild("head", ModelPartBuilder.create().uv(0, 0).cuboid(-2.0F, -4.0F, -6.0F, 3.0F, 4.0F, 6.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 24.0F, 0.0F));

		ModelPartData cube_r3 = head.addChild("cube_r3", ModelPartBuilder.create().uv(0, 0).cuboid(0.0F, -1.5F, -1.5F, 0.0F, 2.0F, 3.0F, new Dilation(0.0F)), ModelTransform.of(-0.5F, -4.0F, -6.0F, 0.9553F, -0.5236F, -0.6155F));

		ModelPartData cube_r4 = head.addChild("cube_r4", ModelPartBuilder.create().uv(0, 16).cuboid(0.0F, -1.5F, -1.5F, 0.0F, 2.0F, 3.0F, new Dilation(0.0F)), ModelTransform.of(-0.5F, -4.0F, -6.0F, 0.9553F, 0.5236F, 0.6155F));

		ModelPartData left_fin = head.addChild("left_fin", ModelPartBuilder.create().uv(9, 0).cuboid(-5.0F, 0.0F, -4.0F, 3.0F, 0.0F, 3.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 0.0F, 0.0F));

		ModelPartData right_fin = head.addChild("right_fin", ModelPartBuilder.create().uv(9, 3).cuboid(1.0F, 0.0F, -4.0F, 3.0F, 0.0F, 3.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 0.0F, 0.0F));

		ModelPartData top_fin_head = head.addChild("top_fin_head", ModelPartBuilder.create().uv(11, 7).cuboid(-0.5F, -5.0F, -4.0F, 0.0F, 1.0F, 3.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 0.0F, 0.0F));

		ModelPartData top_fin_body = top_fin_head.addChild("top_fin_body", ModelPartBuilder.create().uv(18, 7).cuboid(-0.5F, -5.0F, -1.0F, 0.0F, 1.0F, 3.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 0.0F, 0.0F));
		return TexturedModelData.of(modelData, 32, 32);
	}
	@Override
	public void setAngles(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
	}
	@Override
	public void render(MatrixStack matrices, VertexConsumer vertexConsumer, int light, int overlay, float red, float green, float blue, float alpha) {
		body.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		tail.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		head.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
	}
}