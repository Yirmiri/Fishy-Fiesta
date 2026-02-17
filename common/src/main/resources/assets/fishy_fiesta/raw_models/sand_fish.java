// Made with Blockbench 5.0.7
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


public class sand_fish<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("modid", "sand_fish"), "main");
	private final ModelPart root;
	private final ModelPart head;
	private final ModelPart body_front;
	private final ModelPart right_fin;
	private final ModelPart left_fin;
	private final ModelPart fin_back_1;
	private final ModelPart fin_back_2;
	private final ModelPart body;
	private final ModelPart tail;

	public sand_fish(ModelPart root) {
		this.root = root.getChild("root");
		this.head = this.root.getChild("head");
		this.body_front = this.head.getChild("body_front");
		this.right_fin = this.body_front.getChild("right_fin");
		this.left_fin = this.body_front.getChild("left_fin");
		this.fin_back_1 = this.root.getChild("fin_back_1");
		this.fin_back_2 = this.root.getChild("fin_back_2");
		this.body = this.root.getChild("body");
		this.tail = this.body.getChild("tail");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition root = partdefinition.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, 29.0F, -4.0F));

		PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(18, 22).addBox(-1.5F, -2.5F, -9.0F, 3.0F, 5.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(8, 29).addBox(-1.5F, -2.5F, -10.0F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(0, 23).addBox(-1.5F, 2.5F, -9.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -6.0F, 4.0F));

		PartDefinition body_front = head.addOrReplaceChild("body_front", CubeListBuilder.create().texOffs(0, 12).addBox(-1.5F, -2.5F, 0.0F, 3.0F, 5.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, -6.0F));

		PartDefinition right_fin = body_front.addOrReplaceChild("right_fin", CubeListBuilder.create().texOffs(16, 30).addBox(-2.0F, -1.0F, 0.0F, 2.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5F, 1.5F, 2.0F, -1.5708F, 0.0F, -0.7854F));

		PartDefinition left_fin = body_front.addOrReplaceChild("left_fin", CubeListBuilder.create().texOffs(20, 30).addBox(0.0F, -1.0F, 0.0F, 2.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5F, 1.5F, 2.0F, -1.5708F, 0.0F, 0.7854F));

		PartDefinition fin_back_1 = root.addOrReplaceChild("fin_back_1", CubeListBuilder.create().texOffs(12, 23).addBox(0.0F, -1.0F, 0.0F, 0.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -10.5F, 1.0F));

		PartDefinition fin_back_2 = root.addOrReplaceChild("fin_back_2", CubeListBuilder.create().texOffs(0, 29).addBox(0.0F, -1.0F, 1.0F, 0.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -10.5F, 3.0F));

		PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-1.5F, -2.5F, 0.0F, 3.0F, 5.0F, 7.0F, new CubeDeformation(0.0F))
		.texOffs(18, 12).addBox(0.0F, 2.5F, 0.0F, 0.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -6.0F, 4.0F));

		PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(20, 0).addBox(0.0F, -2.5F, 0.0F, 0.0F, 5.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 7.0F));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {

	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		root.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}