// Made with Blockbench 5.0.7
// Exported for Minecraft version 1.17+ for Yarn
// Paste this class into your mod and generate all required imports
public class red_snapper extends EntityModel<Entity> {
	private final ModelPart root;
	private final ModelPart body;
	private final ModelPart left_fin;
	private final ModelPart right_fin;
	private final ModelPart tail;
	private final ModelPart tail_fin;
	public red_snapper(ModelPart root) {
		this.root = root.getChild("root");
		this.body = this.root.getChild("body");
		this.left_fin = this.root.getChild("left_fin");
		this.right_fin = this.root.getChild("right_fin");
		this.tail = this.root.getChild("tail");
		this.tail_fin = this.tail.getChild("tail_fin");
	}
	public static TexturedModelData getTexturedModelData() {
		ModelData modelData = new ModelData();
		ModelPartData modelPartData = modelData.getRoot();
		ModelPartData root = modelPartData.addChild("root", ModelPartBuilder.create(), ModelTransform.pivot(0.0F, 26.5F, 0.0F));

		ModelPartData body = root.addChild("body", ModelPartBuilder.create().uv(0, 0).cuboid(-1.5F, -4.0F, -5.0F, 3.0F, 7.0F, 10.0F, new Dilation(0.0F))
		.uv(0, 21).cuboid(0.0F, -6.0F, -3.0F, 0.0F, 2.0F, 7.0F, new Dilation(0.0F))
		.uv(16, 0).cuboid(-1.5F, -2.0F, -8.0F, 3.0F, 5.0F, 3.0F, new Dilation(0.0F))
		.uv(7, 11).cuboid(0.0F, 2.0F, 2.0F, 0.0F, 3.0F, 6.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, -3.0F, 0.0F));

		ModelPartData cube_r1 = body.addChild("cube_r1", ModelPartBuilder.create().uv(24, 17).cuboid(0.0F, 0.0F, -2.0F, 0.0F, 3.0F, 2.0F, new Dilation(0.0F)), ModelTransform.of(-0.5F, 3.0F, -1.0F, 0.0F, 0.0F, 0.6981F));

		ModelPartData cube_r2 = body.addChild("cube_r2", ModelPartBuilder.create().uv(24, 17).mirrored().cuboid(0.0F, 0.0F, -2.0F, 0.0F, 3.0F, 2.0F, new Dilation(0.0F)).mirrored(false), ModelTransform.of(0.5F, 3.0F, -1.0F, 0.0F, 0.0F, -0.6981F));

		ModelPartData left_fin = root.addChild("left_fin", ModelPartBuilder.create(), ModelTransform.pivot(1.5F, -2.0F, 0.0F));

		ModelPartData cube_r3 = left_fin.addChild("cube_r3", ModelPartBuilder.create().uv(22, 13).mirrored().cuboid(0.0F, 0.0F, -2.0F, 0.0F, 2.0F, 4.0F, new Dilation(0.0F)).mirrored(false), ModelTransform.of(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -1.0472F));

		ModelPartData right_fin = root.addChild("right_fin", ModelPartBuilder.create(), ModelTransform.pivot(-1.5F, -2.0F, 0.0F));

		ModelPartData cube_r4 = right_fin.addChild("cube_r4", ModelPartBuilder.create().uv(22, 13).cuboid(0.0F, 0.0F, -2.0F, 0.0F, 2.0F, 4.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0472F));

		ModelPartData tail = root.addChild("tail", ModelPartBuilder.create().uv(0, 17).cuboid(-1.0F, -1.5F, 0.0F, 2.0F, 3.0F, 3.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, -3.5F, 5.0F));

		ModelPartData tail_fin = tail.addChild("tail_fin", ModelPartBuilder.create().uv(0, 19).cuboid(0.0F, -2.5F, 0.0F, 0.0F, 5.0F, 4.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 0.0F, 3.0F));
		return TexturedModelData.of(modelData, 32, 32);
	}
	@Override
	public void setAngles(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
	}
	@Override
	public void render(MatrixStack matrices, VertexConsumer vertexConsumer, int light, int overlay, float red, float green, float blue, float alpha) {
		root.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
	}
}