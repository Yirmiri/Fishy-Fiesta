// Made with Blockbench 4.10.4
// Exported for Minecraft version 1.17+ for Yarn
// Paste this class into your mod and generate all required imports

package com.example.mod;
   
public class horseshoe_crab extends EntityModel<Entity> {
	private final ModelPart body;
	private final ModelPart hind_left_legs;
	private final ModelPart left_legs;
	private final ModelPart hind_right_legs;
	private final ModelPart right_legs;
	private final ModelPart tail;
	private final ModelPart tail2;
	public horseshoe_crab(ModelPart root) {
		this.body = root.getChild("body");
		this.hind_left_legs = root.getChild("hind_left_legs");
		this.left_legs = root.getChild("left_legs");
		this.hind_right_legs = root.getChild("hind_right_legs");
		this.right_legs = root.getChild("right_legs");
		this.tail = root.getChild("tail");
		this.tail2 = root.getChild("tail2");
	}
	public static TexturedModelData getTexturedModelData() {
		ModelData modelData = new ModelData();
		ModelPartData modelPartData = modelData.getRoot();
		ModelPartData body = modelPartData.addChild("body", ModelPartBuilder.create().uv(0, 0).cuboid(-5.0F, -4.1953F, -4.3333F, 10.0F, 4.0F, 8.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 23.6953F, -3.6667F));

		ModelPartData left_spikes_r1 = body.addChild("left_spikes_r1", ModelPartBuilder.create().uv(0, 16).cuboid(0.0F, -2.0F, -3.5F, 0.0F, 2.0F, 7.0F, new Dilation(0.0F)), ModelTransform.of(-2.0F, -4.1953F, 0.1667F, 0.0F, 0.0F, -0.7854F));

		ModelPartData right_spikes_r1 = body.addChild("right_spikes_r1", ModelPartBuilder.create().uv(14, 16).cuboid(0.0F, -2.0F, -3.5F, 0.0F, 2.0F, 7.0F, new Dilation(0.0F)), ModelTransform.of(2.0F, -4.1953F, 0.1667F, 0.0F, 0.0F, 0.7854F));

		ModelPartData hind_left_legs = body.addChild("hind_left_legs", ModelPartBuilder.create(), ModelTransform.pivot(-2.0F, -0.1953F, 1.6667F));

		ModelPartData hind_left_legs_r1 = hind_left_legs.addChild("hind_left_legs_r1", ModelPartBuilder.create().uv(21, 12).cuboid(-3.0F, 0.0F, -2.0F, 3.0F, 0.0F, 3.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.1745F));

		ModelPartData left_legs = body.addChild("left_legs", ModelPartBuilder.create(), ModelTransform.pivot(-2.0F, -0.1953F, -0.3333F));

		ModelPartData left_legs_r1 = left_legs.addChild("left_legs_r1", ModelPartBuilder.create().uv(21, 15).cuboid(-3.0F, 0.0F, -2.0F, 3.0F, 0.0F, 3.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 0.0F, -1.0F, 0.0F, 0.0F, -0.1745F));

		ModelPartData hind_right_legs = body.addChild("hind_right_legs", ModelPartBuilder.create(), ModelTransform.pivot(2.0F, -0.1953F, 2.6667F));

		ModelPartData hind_right_legs_r1 = hind_right_legs.addChild("hind_right_legs_r1", ModelPartBuilder.create().uv(15, 12).cuboid(0.0F, 0.0F, -3.0F, 3.0F, 0.0F, 3.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.1745F));

		ModelPartData right_legs = body.addChild("right_legs", ModelPartBuilder.create(), ModelTransform.pivot(2.0F, -0.1953F, -0.3333F));

		ModelPartData right_legs_r1 = right_legs.addChild("right_legs_r1", ModelPartBuilder.create().uv(15, 15).cuboid(0.0F, 0.0F, -3.0F, 3.0F, 0.0F, 3.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.1745F));

		ModelPartData tail = body.addChild("tail", ModelPartBuilder.create().uv(0, 12).cuboid(-3.0F, -1.5F, -1.0F, 6.0F, 3.0F, 6.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, -1.7053F, 2.6667F));

		ModelPartData tail2 = tail.addChild("tail2", ModelPartBuilder.create().uv(0, 13).cuboid(0.0F, -1.0F, 0.0F, 0.0F, 2.0F, 8.0F, new Dilation(0.0F)), ModelTransform.pivot(-0.0423F, 0.4609F, 5.0032F));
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