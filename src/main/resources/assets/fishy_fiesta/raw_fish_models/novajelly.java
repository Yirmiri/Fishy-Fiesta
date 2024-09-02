// Made with Blockbench 4.10.4
// Exported for Minecraft version 1.17+ for Yarn
// Paste this class into your mod and generate all required imports
public class novajelly extends EntityModel<Entity> {
	private final ModelPart body;
	private final ModelPart tentacles;
	private final ModelPart tentacle_1;
	private final ModelPart tentacle_bend_1;
	private final ModelPart tentacle_2;
	private final ModelPart tentacle_bend_2;
	private final ModelPart tentacle_3;
	private final ModelPart tentacle_bend_3;
	private final ModelPart tentacle_4;
	private final ModelPart tentacle_bend_4;
	public novajelly(ModelPart root) {
		this.body = root.getChild("body");
		this.tentacles = root.getChild("tentacles");
		this.tentacle_1 = root.getChild("tentacle_1");
		this.tentacle_bend_1 = root.getChild("tentacle_bend_1");
		this.tentacle_2 = root.getChild("tentacle_2");
		this.tentacle_bend_2 = root.getChild("tentacle_bend_2");
		this.tentacle_3 = root.getChild("tentacle_3");
		this.tentacle_bend_3 = root.getChild("tentacle_bend_3");
		this.tentacle_4 = root.getChild("tentacle_4");
		this.tentacle_bend_4 = root.getChild("tentacle_bend_4");
	}
	public static TexturedModelData getTexturedModelData() {
		ModelData modelData = new ModelData();
		ModelPartData modelPartData = modelData.getRoot();
		ModelPartData body = modelPartData.addChild("body", ModelPartBuilder.create().uv(0, 0).cuboid(-8.0F, -19.0F, -8.0F, 16.0F, 14.0F, 16.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 18.0F, 0.0F));

		ModelPartData cube_r1 = body.addChild("cube_r1", ModelPartBuilder.create().uv(0, 23).cuboid(0.0F, 0.0F, -8.0F, 0.0F, 13.0F, 16.0F, new Dilation(0.0F)), ModelTransform.of(4.0F, -5.0F, 0.0F, 0.0F, 0.0F, -0.5236F));

		ModelPartData cube_r2 = body.addChild("cube_r2", ModelPartBuilder.create().uv(0, 39).cuboid(-8.0F, 0.0F, 0.0F, 16.0F, 13.0F, 0.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, -5.0F, 4.0F, 0.5236F, 0.0F, 0.0F));

		ModelPartData cube_r3 = body.addChild("cube_r3", ModelPartBuilder.create().uv(0, 23).cuboid(0.0F, 0.0F, -8.0F, 0.0F, 13.0F, 16.0F, new Dilation(0.0F)), ModelTransform.of(-4.0F, -5.0F, 0.0F, 0.0F, 0.0F, 0.5236F));

		ModelPartData cube_r4 = body.addChild("cube_r4", ModelPartBuilder.create().uv(0, 39).cuboid(-8.0F, 0.0F, 0.0F, 16.0F, 13.0F, 0.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, -5.0F, -4.0F, -0.5236F, 0.0F, 0.0F));

		ModelPartData cube_r5 = body.addChild("cube_r5", ModelPartBuilder.create().uv(0, 10).cuboid(0.0F, 0.0F, -10.0F, 0.0F, 9.0F, 20.0F, new Dilation(0.0F)), ModelTransform.of(8.0F, -6.0F, 0.0F, 0.0F, 0.0F, -0.5236F));

		ModelPartData cube_r6 = body.addChild("cube_r6", ModelPartBuilder.create().uv(0, 30).cuboid(-10.0F, 0.0F, 0.0F, 20.0F, 9.0F, 0.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, -6.0F, 8.0F, 0.5236F, 0.0F, 0.0F));

		ModelPartData cube_r7 = body.addChild("cube_r7", ModelPartBuilder.create().uv(0, 10).cuboid(0.0F, 0.0F, -10.0F, 0.0F, 9.0F, 20.0F, new Dilation(0.0F)), ModelTransform.of(-8.0F, -6.0F, 0.0F, 0.0F, 0.0F, 0.5236F));

		ModelPartData cube_r8 = body.addChild("cube_r8", ModelPartBuilder.create().uv(0, 30).cuboid(-10.0F, 0.0F, 0.0F, 20.0F, 9.0F, 0.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, -6.0F, -8.0F, -0.5236F, 0.0F, 0.0F));

		ModelPartData tentacles = modelPartData.addChild("tentacles", ModelPartBuilder.create(), ModelTransform.of(0.0F, 24.0F, 1.0F, 0.0F, -0.7854F, 0.0F));

		ModelPartData tentacle_1 = tentacles.addChild("tentacle_1", ModelPartBuilder.create().uv(0, 40).cuboid(-2.847F, -10.6252F, -6.0F, 0.0F, 20.0F, 12.0F, new Dilation(0.0F)), ModelTransform.of(-2.75F, 0.0F, -0.75F, 0.0F, 0.0F, 0.2618F));

		ModelPartData tentacle_bend_1 = tentacle_1.addChild("tentacle_bend_1", ModelPartBuilder.create().uv(0, 60).cuboid(-2.847F, -10.6252F, -6.0F, 0.0F, 20.0F, 12.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 20.0F, 0.0F));

		ModelPartData tentacle_2 = tentacles.addChild("tentacle_2", ModelPartBuilder.create().uv(0, 52).cuboid(-6.0F, -10.6252F, 2.847F, 12.0F, 20.0F, 0.0F, new Dilation(0.0F)), ModelTransform.of(-0.75F, 0.0F, 1.25F, 0.2618F, 0.0F, 0.0F));

		ModelPartData tentacle_bend_2 = tentacle_2.addChild("tentacle_bend_2", ModelPartBuilder.create().uv(0, 72).cuboid(-6.0F, -10.6252F, 2.847F, 12.0F, 20.0F, 0.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 20.0F, 0.0F));

		ModelPartData tentacle_3 = tentacles.addChild("tentacle_3", ModelPartBuilder.create().uv(0, 40).cuboid(2.847F, -10.6252F, -6.0F, 0.0F, 20.0F, 12.0F, new Dilation(0.0F)), ModelTransform.of(1.25F, 0.0F, -0.75F, 0.0F, 0.0F, -0.2618F));

		ModelPartData tentacle_bend_3 = tentacle_3.addChild("tentacle_bend_3", ModelPartBuilder.create().uv(0, 60).cuboid(2.847F, -10.6252F, -6.0F, 0.0F, 20.0F, 12.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 20.0F, 0.0F));

		ModelPartData tentacle_4 = tentacles.addChild("tentacle_4", ModelPartBuilder.create().uv(0, 52).cuboid(-6.0F, -10.6252F, -2.847F, 12.0F, 20.0F, 0.0F, new Dilation(0.0F)), ModelTransform.of(-0.75F, 0.0F, -2.75F, -0.2618F, 0.0F, 0.0F));

		ModelPartData tentacle_bend_4 = tentacle_4.addChild("tentacle_bend_4", ModelPartBuilder.create().uv(0, 72).cuboid(-6.0F, -10.6252F, -2.847F, 12.0F, 20.0F, 0.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 20.0F, 0.0F));
		return TexturedModelData.of(modelData, 128, 128);
	}
	@Override
	public void setAngles(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
	}
	@Override
	public void render(MatrixStack matrices, VertexConsumer vertexConsumer, int light, int overlay, float red, float green, float blue, float alpha) {
		body.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		tentacles.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
	}
}