// Made with Blockbench 4.10.4
// Exported for Minecraft version 1.17+ for Yarn
// Paste this class into your mod and generate all required imports
public class parrotfish extends EntityModel<ParrotfishEntity> {
	private final ModelPart body;
	private final ModelPart back_fin;
	private final ModelPart bottom_fin;
	private final ModelPart head;
	private final ModelPart mouth;
	private final ModelPart beak;
	private final ModelPart tail;
	private final ModelPart tail_fin;
	private final ModelPart right_fin;
	private final ModelPart left_fin;
	private final ModelPart right_bottom_fin;
	private final ModelPart left_bottom_fin;
	public parrotfish(ModelPart root) {
		this.body = root.getChild("body");
		this.back_fin = root.getChild("back_fin");
		this.bottom_fin = root.getChild("bottom_fin");
		this.head = root.getChild("head");
		this.mouth = root.getChild("mouth");
		this.beak = root.getChild("beak");
		this.tail = root.getChild("tail");
		this.tail_fin = root.getChild("tail_fin");
		this.right_fin = root.getChild("right_fin");
		this.left_fin = root.getChild("left_fin");
		this.right_bottom_fin = root.getChild("right_bottom_fin");
		this.left_bottom_fin = root.getChild("left_bottom_fin");
	}
	public static TexturedModelData getTexturedModelData() {
		ModelData modelData = new ModelData();
		ModelPartData modelPartData = modelData.getRoot();
		ModelPartData body = modelPartData.addChild("body", ModelPartBuilder.create().uv(0, 0).cuboid(-2.5F, -11.0F, -8.0F, 5.0F, 11.0F, 16.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 24.0F, 0.0F));

		ModelPartData back_fin = modelPartData.addChild("back_fin", ModelPartBuilder.create().uv(0, 48).cuboid(0.0F, -13.0F, -6.0F, 0.0F, 2.0F, 14.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 24.0F, 0.0F));

		ModelPartData bottom_fin = modelPartData.addChild("bottom_fin", ModelPartBuilder.create().uv(0, 50).cuboid(0.0F, -2.0F, 2.0F, 0.0F, 3.0F, 9.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 24.0F, 0.0F));

		ModelPartData head = modelPartData.addChild("head", ModelPartBuilder.create().uv(0, 27).cuboid(-2.5F, -3.0F, -5.0F, 5.0F, 6.0F, 5.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 18.0F, -8.0F));

		ModelPartData mouth = modelPartData.addChild("mouth", ModelPartBuilder.create().uv(0, 38).cuboid(-2.5F, 3.0F, -3.0F, 5.0F, 3.0F, 3.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 18.0F, -8.0F));

		ModelPartData beak = modelPartData.addChild("beak", ModelPartBuilder.create().uv(0, 44).cuboid(-2.5F, 3.0F, -5.0F, 5.0F, 3.0F, 2.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 18.0F, -8.0F));

		ModelPartData tail = modelPartData.addChild("tail", ModelPartBuilder.create().uv(26, 3).cuboid(-1.5F, -3.0F, 0.0F, 3.0F, 6.0F, 7.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 19.0F, 8.0F));

		ModelPartData tail_fin = tail.addChild("tail_fin", ModelPartBuilder.create().uv(20, 19).cuboid(0.0F, -6.5F, 0.0F, 0.0F, 13.0F, 8.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 0.0F, 6.0F));

		ModelPartData right_fin = modelPartData.addChild("right_fin", ModelPartBuilder.create().uv(0, -6).cuboid(0.0F, 0.0F, 0.0F, 0.0F, 5.0F, 6.0F, new Dilation(0.0F)), ModelTransform.of(2.5F, 21.0F, -5.0F, 0.0F, 0.0F, -0.8727F));

		ModelPartData left_fin = modelPartData.addChild("left_fin", ModelPartBuilder.create().uv(0, -1).cuboid(0.0F, 0.0F, 0.0F, 0.0F, 5.0F, 6.0F, new Dilation(0.0F)), ModelTransform.of(-2.5F, 21.0F, -5.0F, 0.0F, 0.0F, 0.8727F));

		ModelPartData right_bottom_fin = modelPartData.addChild("right_bottom_fin", ModelPartBuilder.create(), ModelTransform.pivot(0.0F, 24.0F, -4.0F));

		ModelPartData cube_r1 = right_bottom_fin.addChild("cube_r1", ModelPartBuilder.create().uv(0, 6).cuboid(0.0F, 0.0F, 0.0F, 0.0F, 3.0F, 4.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.7854F));

		ModelPartData left_bottom_fin = modelPartData.addChild("left_bottom_fin", ModelPartBuilder.create(), ModelTransform.pivot(0.0F, 24.0F, -4.0F));

		ModelPartData cube_r2 = left_bottom_fin.addChild("cube_r2", ModelPartBuilder.create().uv(0, 9).cuboid(0.0F, 0.0F, 0.0F, 0.0F, 3.0F, 4.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.7854F));
		return TexturedModelData.of(modelData, 64, 64);
	}
	@Override
	public void setAngles(ParrotfishEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
	}
	@Override
	public void render(MatrixStack matrices, VertexConsumer vertexConsumer, int light, int overlay, float red, float green, float blue, float alpha) {
		body.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		back_fin.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		bottom_fin.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		head.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		mouth.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		beak.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		tail.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		right_fin.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		left_fin.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		right_bottom_fin.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		left_bottom_fin.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
	}
}