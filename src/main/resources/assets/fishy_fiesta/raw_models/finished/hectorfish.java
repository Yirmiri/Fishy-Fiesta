// Made with Blockbench 4.10.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


public class hectorfish<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("modid", "hectorfish"), "main");
	private final ModelPart head;
	private final ModelPart right_fin;
	private final ModelPart left_fin;
	private final ModelPart body;
	private final ModelPart tail;

	public hectorfish(ModelPart root) {
		this.head = root.getChild("head");
		this.right_fin = root.getChild("right_fin");
		this.left_fin = root.getChild("left_fin");
		this.body = root.getChild("body");
		this.tail = root.getChild("tail");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition head = partdefinition.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-6.0F, -4.0F, -1.0F, 6.0F, 7.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(0, 18).addBox(-7.0F, -3.0F, -1.0F, 1.0F, 5.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(14, 9).addBox(-4.0F, -6.0F, 0.0F, 8.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(14, 0).addBox(-4.0F, 3.0F, 0.0F, 8.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 18.0F, 0.0F, 0.0F, -1.5708F, 0.0F));

		PartDefinition right_fin = head.addOrReplaceChild("right_fin", CubeListBuilder.create(), PartPose.offset(-2.0F, 1.0F, -1.0F));

		PartDefinition cube_r1 = right_fin.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(4, 18).addBox(-4.0F, -2.0F, -0.91F, 5.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 2.0F, -0.75F, -0.7854F, 0.0F, 0.0F));

		PartDefinition left_fin = head.addOrReplaceChild("left_fin", CubeListBuilder.create(), PartPose.offset(-2.0F, 1.0F, 1.0F));

		PartDefinition cube_r2 = left_fin.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(16, 7).addBox(-1.0F, -2.0F, 0.91F, 5.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 2.0F, 0.75F, 0.7854F, 0.0F, 0.0F));

		PartDefinition body = partdefinition.addOrReplaceChild("body", CubeListBuilder.create().texOffs(14, 11).addBox(0.5F, -3.0F, -1.0F, 3.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 18.0F, -0.5F, 0.0F, -1.5708F, 0.0F));

		PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(16, 2).addBox(0.0F, -1.5F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(0, 9).addBox(2.0F, -4.5F, 0.0F, 7.0F, 9.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(3.5F, -0.5F, 0.0F));

		return LayerDefinition.create(meshdefinition, 32, 32);
	}

	@Override
	public void setupAnim(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {

	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		head.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		body.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}