// Made with Blockbench 4.10.4
// Exported for Minecraft version 1.17+ for Yarn
// Paste this class into your mod and generate all required imports

package com.example.mod;
   
public class june_sucker extends EntityModel<Entity> {
	private final ModelPart body;
	private final ModelPart tail;
	private final ModelPart tail_fin;
	private final ModelPart head;
	private final ModelPart head_fin_left;
	private final ModelPart sucker;
	private final ModelPart head_fin_right;
	private final ModelPart body_fin;
	public june_sucker(ModelPart root) {
		this.body = root.getChild("body");
		this.tail = root.getChild("tail");
		this.tail_fin = root.getChild("tail_fin");
		this.head = root.getChild("head");
		this.head_fin_left = root.getChild("head_fin_left");
		this.sucker = root.getChild("sucker");
		this.head_fin_right = root.getChild("head_fin_right");
		this.body_fin = root.getChild("body_fin");
	}
	public static TexturedModelData getTexturedModelData() {
		ModelData modelData = new ModelData();
		ModelPartData modelPartData = modelData.getRoot();
		ModelPartData body = modelPartData.addChild("body", ModelPartBuilder.create().uv(0, 8).cuboid(-1.0F, -1.9786F, -1.75F, 2.0F, 3.0F, 5.0F, new Dilation(0.0F))
		.uv(6, 13).cuboid(0.0F, -3.9786F, -2.75F, 0.0F, 2.0F, 3.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 19.9786F, 0.75F));

		ModelPartData body_fin_left_r1 = body.addChild("body_fin_left_r1", ModelPartBuilder.create().uv(0, 8).cuboid(0.0F, 0.0F, -1.5F, 0.0F, 2.0F, 2.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 1.0214F, 0.75F, 0.0F, 0.0F, 0.7854F));

		ModelPartData body_fin_right_r1 = body.addChild("body_fin_right_r1", ModelPartBuilder.create().uv(0, 6).cuboid(0.0F, 0.0F, -1.5F, 0.0F, 2.0F, 2.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 1.0214F, 0.75F, 0.0F, 0.0F, -0.7854F));

		ModelPartData tail = body.addChild("tail", ModelPartBuilder.create().uv(9, 0).cuboid(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 3.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, -0.9786F, 3.25F));

		ModelPartData tail_fin = tail.addChild("tail_fin", ModelPartBuilder.create().uv(0, 13).cuboid(0.0F, -2.0F, 0.0F, 0.0F, 3.0F, 3.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 0.0F, 3.0F));

		ModelPartData head = body.addChild("head", ModelPartBuilder.create().uv(0, 0).cuboid(-1.0F, -1.5F, -5.0F, 2.0F, 3.0F, 5.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, -0.4786F, -1.75F));

		ModelPartData head_fin_left = head.addChild("head_fin_left", ModelPartBuilder.create().uv(10, 8).cuboid(-2.0F, 0.0F, -0.5F, 2.0F, 0.0F, 3.0F, new Dilation(0.0F)), ModelTransform.pivot(-1.0F, 1.5F, -2.5F));

		ModelPartData sucker = head.addChild("sucker", ModelPartBuilder.create(), ModelTransform.pivot(0.0F, 1.5F, -5.0F));

		ModelPartData sucker_r1 = sucker.addChild("sucker_r1", ModelPartBuilder.create().uv(0, 0).cuboid(-1.0F, 0.0F, -0.5F, 2.0F, 0.0F, 1.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 0.0F, 0.0F, -0.7854F, 0.0F, 0.0F));

		ModelPartData head_fin_right = head.addChild("head_fin_right", ModelPartBuilder.create().uv(6, 8).cuboid(0.0F, 0.0F, -0.5F, 2.0F, 0.0F, 3.0F, new Dilation(0.0F)), ModelTransform.pivot(1.0F, 1.5F, -2.5F));

		ModelPartData body_fin = body.addChild("body_fin", ModelPartBuilder.create().uv(9, 8).cuboid(0.0F, -0.5F, -1.0F, 0.0F, 2.0F, 3.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 0.5214F, 3.25F));
		return TexturedModelData.of(modelData, 32, 32);
	}
	@Override
	public void setAngles(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
	}
	@Override
	public void render(MatrixStack matrices, VertexConsumer vertexConsumer, int light, int overlay, float red, float green, float blue, float alpha) {
		body.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
	}
}