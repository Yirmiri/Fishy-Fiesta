// Made with Blockbench 5.0.7
// Exported for Minecraft version 1.17+ for Yarn
// Paste this class into your mod and generate all required imports
public class CornetsfishEntityModel extends EntityModel<Entity> {
	private final ModelPart root;
	private final ModelPart head;
	private final ModelPart head_fin;
	private final ModelPart body;
	private final ModelPart body_fin;
	private final ModelPart body2;
	private final ModelPart body3;
	private final ModelPart tail;
	public CornetsfishEntityModel(ModelPart root) {
		this.root = root.getChild("root");
		this.head = this.root.getChild("head");
		this.head_fin = this.head.getChild("head_fin");
		this.body = this.head.getChild("body");
		this.body_fin = this.body.getChild("body_fin");
		this.body2 = this.body.getChild("body2");
		this.body3 = this.body2.getChild("body3");
		this.tail = this.body3.getChild("tail");
	}
	public static TexturedModelData getTexturedModelData() {
		ModelData modelData = new ModelData();
		ModelPartData modelPartData = modelData.getRoot();
		ModelPartData root = modelPartData.addChild("root", ModelPartBuilder.create(), ModelTransform.pivot(0.0F, 25.5F, -16.0F));

		ModelPartData head = root.addChild("head", ModelPartBuilder.create().uv(0, 0).cuboid(-0.5F, -0.5F, -3.0F, 1.0F, 1.0F, 10.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, -1.5F, -9.0F));

		ModelPartData head_fin = head.addChild("head_fin", ModelPartBuilder.create().uv(0, 24).cuboid(0.0F, -0.5F, -2.0F, 0.0F, 1.0F, 4.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, -1.0F, 5.0F));

		ModelPartData body = head.addChild("body", ModelPartBuilder.create().uv(0, 11).cuboid(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 14.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 0.0F, 7.0F));

		ModelPartData body_fin = body.addChild("body_fin", ModelPartBuilder.create().uv(0, 17).cuboid(0.0F, -0.5F, -5.0F, 0.0F, 1.0F, 10.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, -1.0F, 5.0F));

		ModelPartData body2 = body.addChild("body2", ModelPartBuilder.create().uv(0, 11).cuboid(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 14.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 0.0F, 14.0F));

		ModelPartData body3 = body2.addChild("body3", ModelPartBuilder.create().uv(0, 11).cuboid(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 14.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 0.0F, 14.0F));

		ModelPartData tail = body3.addChild("tail", ModelPartBuilder.create().uv(0, 18).cuboid(0.0F, -0.5F, 0.0F, 0.0F, 1.0F, 8.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 0.0F, 14.0F));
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