// Made with Blockbench 4.10.4
// Exported for Minecraft version 1.17+ for Yarn
// Paste this class into your mod and generate all required imports
public class RedSnapperEntityModel extends EntityModel<Entity> {
	private final ModelPart body;
	private final ModelPart tail;
	private final ModelPart tail_fin;
	private final ModelPart top_fin;
	private final ModelPart left_fin;
	private final ModelPart left_body_fin;
	private final ModelPart right_fin;
	private final ModelPart right_body_fin;
	private final ModelPart under_fin;
	private final ModelPart head;
	public RedSnapperEntityModel(ModelPart root) {
		this.body = root.getChild("body");
		this.tail = root.getChild("tail");
		this.tail_fin = root.getChild("tail_fin");
		this.top_fin = root.getChild("top_fin");
		this.left_fin = root.getChild("left_fin");
		this.left_body_fin = root.getChild("left_body_fin");
		this.right_fin = root.getChild("right_fin");
		this.right_body_fin = root.getChild("right_body_fin");
		this.under_fin = root.getChild("under_fin");
		this.head = root.getChild("head");
	}
	public static TexturedModelData getTexturedModelData() {
		ModelData modelData = new ModelData();
		ModelPartData modelPartData = modelData.getRoot();
		ModelPartData body = modelPartData.addChild("body", ModelPartBuilder.create().uv(0, 0).cuboid(-1.5F, -3.5F, -5.0F, 3.0F, 7.0F, 10.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 20.5F, 0.0F));

		ModelPartData tail = modelPartData.addChild("tail", ModelPartBuilder.create().uv(0, 17).cuboid(-1.0F, -1.5F, 0.0F, 2.0F, 3.0F, 3.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 20.5F, 5.0F));

		ModelPartData tail_fin = tail.addChild("tail_fin", ModelPartBuilder.create().uv(0, 19).cuboid(0.0F, -2.5F, 0.0F, 0.0F, 5.0F, 4.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 0.0F, 3.0F));

		ModelPartData top_fin = modelPartData.addChild("top_fin", ModelPartBuilder.create().uv(0, 21).cuboid(0.0F, -1.0F, -3.5F, 0.0F, 2.0F, 7.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 16.0F, 0.5F));

		ModelPartData left_fin = modelPartData.addChild("left_fin", ModelPartBuilder.create().uv(22, 13).cuboid(0.0F, 0.0F, -2.0F, 0.0F, 2.0F, 4.0F, new Dilation(0.0F)), ModelTransform.of(-1.5F, 22.0F, 0.0F, 0.0F, 0.0F, 1.0472F));

		ModelPartData left_body_fin = modelPartData.addChild("left_body_fin", ModelPartBuilder.create().uv(24, 17).cuboid(0.0F, 0.0F, -2.0F, 0.0F, 3.0F, 2.0F, new Dilation(0.0F)), ModelTransform.of(-0.5F, 24.0F, -1.0F, 0.0F, 0.0F, 0.6981F));

		ModelPartData right_fin = modelPartData.addChild("right_fin", ModelPartBuilder.create().uv(22, 13).mirrored().cuboid(0.0F, 0.0F, -2.0F, 0.0F, 2.0F, 4.0F, new Dilation(0.0F)).mirrored(false), ModelTransform.of(1.5F, 22.0F, 0.0F, 0.0F, 0.0F, -1.0472F));

		ModelPartData right_body_fin = modelPartData.addChild("right_body_fin", ModelPartBuilder.create().uv(24, 17).mirrored().cuboid(0.0F, 0.0F, -2.0F, 0.0F, 3.0F, 2.0F, new Dilation(0.0F)).mirrored(false), ModelTransform.of(0.5F, 24.0F, -1.0F, 0.0F, 0.0F, -0.6981F));

		ModelPartData under_fin = modelPartData.addChild("under_fin", ModelPartBuilder.create().uv(7, 11).cuboid(0.0F, -1.5F, -3.0F, 0.0F, 3.0F, 6.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 24.5F, 5.0F));

		ModelPartData head = modelPartData.addChild("head", ModelPartBuilder.create().uv(16, 0).cuboid(-1.5F, -2.5F, -1.5F, 3.0F, 5.0F, 3.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 21.5F, -6.5F));
		return TexturedModelData.of(modelData, 32, 32);
	}
	@Override
	public void setAngles(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
	}
	@Override
	public void render(MatrixStack matrices, VertexConsumer vertexConsumer, int light, int overlay, float red, float green, float blue, float alpha) {
		body.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		tail.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		top_fin.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		left_fin.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		left_body_fin.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		right_fin.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		right_body_fin.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		under_fin.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
		head.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
	}
}