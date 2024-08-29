// Made with Blockbench 4.10.4
// Exported for Minecraft version 1.17+ for Yarn
// Paste this class into your mod and generate all required imports
public class shrimp extends EntityModel<Entity> {
	private final ModelPart body;
	private final ModelPart right_eye;
	private final ModelPart left_eye;
	private final ModelPart right_antenna;
	private final ModelPart left_antenna;
	private final ModelPart right_legs;
	private final ModelPart left_legs;
	private final ModelPart tail;
	public shrimp(ModelPart root) {
		this.body = root.getChild("body");
		this.right_eye = root.getChild("right_eye");
		this.left_eye = root.getChild("left_eye");
		this.right_antenna = root.getChild("right_antenna");
		this.left_antenna = root.getChild("left_antenna");
		this.right_legs = root.getChild("right_legs");
		this.left_legs = root.getChild("left_legs");
		this.tail = root.getChild("tail");
	}
	public static TexturedModelData getTexturedModelData() {
		ModelData modelData = new ModelData();
		ModelPartData modelPartData = modelData.getRoot();
		ModelPartData body = modelPartData.addChild("body", ModelPartBuilder.create().uv(0, 0).cuboid(-1.0F, -2.0F, -3.0F, 3.0F, 2.0F, 5.0F, new Dilation(0.0F)), ModelTransform.pivot(-0.5F, 24.0F, 0.0F));

		ModelPartData right_eye = body.addChild("right_eye", ModelPartBuilder.create().uv(0, 0).cuboid(-1.0F, -0.985F, 0.0F, 1.0F, 1.0F, 1.0F, new Dilation(0.0F)), ModelTransform.pivot(2.5F, -1.025F, -2.0F));

		ModelPartData left_eye = modelPartData.addChild("left_eye", ModelPartBuilder.create().uv(0, 0).cuboid(-1.0F, -0.985F, 0.0F, 1.0F, 1.0F, 1.0F, new Dilation(0.0F)), ModelTransform.pivot(-1.0F, 22.975F, -2.0F));

		ModelPartData right_antenna = modelPartData.addChild("right_antenna", ModelPartBuilder.create().uv(13, 6).cuboid(0.0F, 0.0F, -3.0F, 1.0F, 0.0F, 3.0F, new Dilation(0.0F))
		.uv(16, 1).cuboid(0.0F, -4.0F, -3.0F, 1.0F, 4.0F, 0.0F, new Dilation(0.0F))
		.uv(15, 0).cuboid(0.0F, -4.0F, -3.0F, 1.0F, 0.0F, 1.0F, new Dilation(0.0F)), ModelTransform.of(0.5F, 23.0F, -3.0F, 0.0F, -0.3491F, 0.0F));

		ModelPartData left_antenna = modelPartData.addChild("left_antenna", ModelPartBuilder.create().uv(13, 6).cuboid(-1.0F, 0.0F, -3.0F, 1.0F, 0.0F, 3.0F, new Dilation(0.0F))
		.uv(16, 1).cuboid(-1.0F, -4.0F, -3.0F, 1.0F, 4.0F, 0.0F, new Dilation(0.0F))
		.uv(15, 0).cuboid(-1.0F, -4.0F, -3.0F, 1.0F, 0.0F, 1.0F, new Dilation(0.0F)), ModelTransform.of(-0.5F, 23.0F, -3.0F, 0.0F, 0.3491F, 0.0F));

		ModelPartData right_legs = modelPartData.addChild("right_legs", ModelPartBuilder.create(), ModelTransform.pivot(1.5F, 24.0F, 0.5F));

		ModelPartData cube_r1 = right_legs.addChild("cube_r1", ModelPartBuilder.create().uv(0, 10).cuboid(0.0F, 0.0F, -2.5F, 0.0F, 2.0F, 5.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.4363F));

		ModelPartData left_legs = modelPartData.addChild("left_legs", ModelPartBuilder.create(), ModelTransform.pivot(-1.5F, 24.0F, 0.5F));

		ModelPartData cube_r2 = left_legs.addChild("cube_r2", ModelPartBuilder.create().uv(0, 10).mirrored().cuboid(0.0F, 0.0F, -2.5F, 0.0F, 2.0F, 5.0F, new Dilation(0.0F)).mirrored(false), ModelTransform.of(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.4363F));

		ModelPartData tail = modelPartData.addChild("tail", ModelPartBuilder.create().uv(0, 7).cuboid(-1.5F, 0.0F, 0.0F, 3.0F, 2.0F, 6.0F, new Dilation(-0.025F)), ModelTransform.of(0.0F, 21.975F, 2.0F, -0.5236F, 0.0F, 0.0F));
		return TexturedModelData.of(modelData, 32, 32);
	}
	@Override
	public void setAngles(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
	}
	@Override
	public void render(MatrixStack matrices, VertexConsumer vertexConsumer, int light, int overlay, float red, float green, float blue, float alpha) {
		body.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		left_eye.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		right_antenna.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		left_antenna.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		right_legs.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		left_legs.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		tail.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
	}
}