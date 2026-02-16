// Made with Blockbench 5.0.7
// Exported for Minecraft version 1.17+ for Yarn
// Paste this class into your mod and generate all required imports
public class bass extends EntityModel<Entity> {
	private final ModelPart root;
	private final ModelPart body;
	private final ModelPart tail;
	private final ModelPart tail_fin;
	private final ModelPart bottom_fin;
	private final ModelPart back_fin;
	private final ModelPart left_fin;
	private final ModelPart right_fin;
	private final ModelPart head;
	private final ModelPart mouth;
	public bass(ModelPart root) {
		this.root = root.getChild("root");
		this.body = this.root.getChild("body");
		this.tail = this.root.getChild("tail");
		this.tail_fin = this.tail.getChild("tail_fin");
		this.bottom_fin = this.root.getChild("bottom_fin");
		this.back_fin = this.root.getChild("back_fin");
		this.left_fin = this.root.getChild("left_fin");
		this.right_fin = this.root.getChild("right_fin");
		this.head = this.root.getChild("head");
		this.mouth = this.root.getChild("mouth");
	}
	public static TexturedModelData getTexturedModelData() {
		ModelData modelData = new ModelData();
		ModelPartData modelPartData = modelData.getRoot();
		ModelPartData root = modelPartData.addChild("root", ModelPartBuilder.create(), ModelTransform.pivot(0.0F, 24.0F, 0.0F));

		ModelPartData body = root.addChild("body", ModelPartBuilder.create().uv(0, 0).cuboid(-2.0F, -3.5F, -7.0F, 4.0F, 7.0F, 14.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, -3.5F, 0.0F));

		ModelPartData tail = root.addChild("tail", ModelPartBuilder.create().uv(0, 30).cuboid(-1.5F, -2.0F, 0.0F, 3.0F, 4.0F, 3.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, -5.0F, 7.0F));

		ModelPartData tail_fin = tail.addChild("tail_fin", ModelPartBuilder.create().uv(0, 32).cuboid(0.0F, -3.0F, 0.0F, 0.0F, 6.0F, 5.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 0.0F, 3.0F));

		ModelPartData bottom_fin = root.addChild("bottom_fin", ModelPartBuilder.create().uv(0, 39).cuboid(0.0F, -1.5F, -2.0F, 0.0F, 3.0F, 4.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, -0.5F, 7.0F));

		ModelPartData back_fin = root.addChild("back_fin", ModelPartBuilder.create().uv(0, 37).cuboid(0.0F, -1.0F, -6.0F, 0.0F, 2.0F, 12.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, -8.0F, 0.0F));

		ModelPartData left_fin = root.addChild("left_fin", ModelPartBuilder.create().uv(0, 41).cuboid(0.0F, 0.0F, -1.0F, 0.0F, 3.0F, 5.0F, new Dilation(0.0F)), ModelTransform.of(-2.0F, -4.0F, -4.0F, 0.0F, 0.0F, 0.7854F));

		ModelPartData right_fin = root.addChild("right_fin", ModelPartBuilder.create().uv(0, 41).mirrored().cuboid(0.0F, 0.0F, -1.0F, 0.0F, 3.0F, 5.0F, new Dilation(0.0F)).mirrored(false), ModelTransform.of(2.0F, -4.0F, -4.0F, 0.0F, 0.0F, -0.7854F));

		ModelPartData head = root.addChild("head", ModelPartBuilder.create().uv(0, 21).cuboid(-1.5F, -2.5F, -2.0F, 3.0F, 5.0F, 4.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, -4.5F, -9.0F));

		ModelPartData mouth = root.addChild("mouth", ModelPartBuilder.create().uv(14, 25).cuboid(-1.5F, -4.0F, -1.0F, 3.0F, 4.0F, 1.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, -2.0F, -11.0F, 0.2618F, 0.0F, 0.0F));
		return TexturedModelData.of(modelData, 64, 64);
	}
	@Override
	public void setAngles(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
	}
	@Override
	public void render(MatrixStack matrices, VertexConsumer vertexConsumer, int light, int overlay, float red, float green, float blue, float alpha) {
		root.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
	}
}