// Made with Blockbench 4.10.4
// Exported for Minecraft version 1.17+ for Yarn
// Paste this class into your mod and generate all required imports

package com.example.mod;
   
public class koi extends EntityModel<Entity> {
	private final ModelPart body;
	private final ModelPart head;
	private final ModelPart dorsal_fin;
	private final ModelPart left_fin;
	private final ModelPart right_fin;
	private final ModelPart tail;
	private final ModelPart tail_fin;
	public koi(ModelPart root) {
		this.body = root.getChild("body");
		this.head = root.getChild("head");
		this.dorsal_fin = root.getChild("dorsal_fin");
		this.left_fin = root.getChild("left_fin");
		this.right_fin = root.getChild("right_fin");
		this.tail = root.getChild("tail");
		this.tail_fin = root.getChild("tail_fin");
	}
	public static TexturedModelData getTexturedModelData() {
		ModelData modelData = new ModelData();
		ModelPartData modelPartData = modelData.getRoot();
		ModelPartData body = modelPartData.addChild("body", ModelPartBuilder.create().uv(0, 10).cuboid(-0.5F, -5.0F, -9.0F, 3.0F, 4.0F, 6.0F, new Dilation(0.0F))
		.uv(0, 0).cuboid(2.5F, -1.0F, -6.0F, 2.0F, 0.0F, 2.0F, new Dilation(0.0F))
		.uv(0, 2).cuboid(-2.5F, -1.0F, -6.0F, 2.0F, 0.0F, 2.0F, new Dilation(0.0F)), ModelTransform.pivot(-1.0F, 25.0F, 7.0F));

		ModelPartData head = body.addChild("head", ModelPartBuilder.create().uv(0, 0).cuboid(-1.5F, -1.75F, -6.125F, 3.0F, 4.0F, 6.0F, new Dilation(0.0F)), ModelTransform.pivot(1.0F, -3.25F, -8.875F));

		ModelPartData dorsal_fin = head.addChild("dorsal_fin", ModelPartBuilder.create().uv(0, 15).cuboid(1.0F, -2.0F, -1.0F, 0.0F, 2.0F, 5.0F, new Dilation(0.0F)), ModelTransform.pivot(-1.0F, -1.75F, -2.125F));

		ModelPartData left_fin = head.addChild("left_fin", ModelPartBuilder.create().uv(14, 6).cuboid(-2.0F, 0.0F, -1.0F, 3.0F, 0.0F, 4.0F, new Dilation(0.0F)), ModelTransform.pivot(-2.5F, 1.25F, -2.125F));

		ModelPartData right_fin = head.addChild("right_fin", ModelPartBuilder.create().uv(14, 15).cuboid(-2.0F, 0.0F, -1.0F, 3.0F, 0.0F, 4.0F, new Dilation(0.0F)), ModelTransform.pivot(3.5F, 1.25F, -2.125F));

		ModelPartData tail = body.addChild("tail", ModelPartBuilder.create().uv(12, 0).cuboid(-0.5F, -4.0F, -3.0F, 3.0F, 3.0F, 3.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 0.0F, 0.0F));

		ModelPartData tail_fin = tail.addChild("tail_fin", ModelPartBuilder.create().uv(12, 4).cuboid(1.0F, -5.0F, -1.0F, 0.0F, 5.0F, 6.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 0.0F, 0.0F));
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