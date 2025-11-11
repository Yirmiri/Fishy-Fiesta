// Made with Blockbench 4.10.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


public class hallucigenia<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("modid", "hallucigenia"), "main");
	private final ModelPart bone;
	private final ModelPart bone9;
	private final ModelPart bone10;
	private final ModelPart bone11;
	private final ModelPart bone12;
	private final ModelPart bone5;
	private final ModelPart bone6;
	private final ModelPart bone7;
	private final ModelPart bone8;
	private final ModelPart bone3;
	private final ModelPart bone4;
	private final ModelPart bone2;

	public hallucigenia(ModelPart root) {
		this.bone = root.getChild("bone");
		this.bone9 = root.getChild("bone9");
		this.bone10 = root.getChild("bone10");
		this.bone11 = root.getChild("bone11");
		this.bone12 = root.getChild("bone12");
		this.bone5 = root.getChild("bone5");
		this.bone6 = root.getChild("bone6");
		this.bone7 = root.getChild("bone7");
		this.bone8 = root.getChild("bone8");
		this.bone3 = root.getChild("bone3");
		this.bone4 = root.getChild("bone4");
		this.bone2 = root.getChild("bone2");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create().texOffs(0, 0).addBox(-1.5F, -1.5F, -9.0F, 3.0F, 3.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offset(-0.5F, 17.25F, -1.0F));

		PartDefinition bone9 = bone.addOrReplaceChild("bone9", CubeListBuilder.create(), PartPose.offset(-1.5F, 1.5F, 0.5F));

		PartDefinition bone10 = bone9.addOrReplaceChild("bone10", CubeListBuilder.create(), PartPose.offset(-0.0179F, -0.0311F, -7.0F));

		PartDefinition leftfrontlegs_r1 = bone10.addOrReplaceChild("leftfrontlegs_r1", CubeListBuilder.create().texOffs(28, 29).addBox(0.0F, 0.0F, -10.5F, 0.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0179F, 0.0311F, 7.0F, 0.0F, 0.0F, 0.4363F));

		PartDefinition bone11 = bone9.addOrReplaceChild("bone11", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, -3.0F));

		PartDefinition leftmiddlelegs_r1 = bone11.addOrReplaceChild("leftmiddlelegs_r1", CubeListBuilder.create().texOffs(0, 26).addBox(0.0F, 0.0F, -6.5F, 0.0F, 6.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 3.0F, 0.0F, 0.0F, 0.4363F));

		PartDefinition bone12 = bone9.addOrReplaceChild("bone12", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 3.0F));

		PartDefinition leftbacklegs_r1 = bone12.addOrReplaceChild("leftbacklegs_r1", CubeListBuilder.create().texOffs(0, 0).addBox(0.0F, 0.0F, 0.5F, 0.0F, 6.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -3.0F, 0.0F, 0.0F, 0.4363F));

		PartDefinition bone5 = bone.addOrReplaceChild("bone5", CubeListBuilder.create(), PartPose.offset(1.5F, 1.5F, 0.5F));

		PartDefinition bone6 = bone5.addOrReplaceChild("bone6", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 3.0F));

		PartDefinition rightbacklegs_r1 = bone6.addOrReplaceChild("rightbacklegs_r1", CubeListBuilder.create().texOffs(24, -1).addBox(0.0F, 0.0F, 0.5F, 0.0F, 6.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -3.0F, 0.0F, 0.0F, -0.4363F));

		PartDefinition bone7 = bone5.addOrReplaceChild("bone7", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, -3.0F));

		PartDefinition rightmiddlelegs_r1 = bone7.addOrReplaceChild("rightmiddlelegs_r1", CubeListBuilder.create().texOffs(14, 26).addBox(0.0F, 0.0F, -6.5F, 0.0F, 6.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 3.0F, 0.0F, 0.0F, -0.4363F));

		PartDefinition bone8 = bone5.addOrReplaceChild("bone8", CubeListBuilder.create(), PartPose.offset(0.0179F, -0.0311F, -7.0F));

		PartDefinition rightfrontlegs_r1 = bone8.addOrReplaceChild("rightfrontlegs_r1", CubeListBuilder.create().texOffs(0, 35).addBox(0.0F, 0.0F, -10.5F, 0.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0179F, 0.0311F, 7.0F, 0.0F, 0.0F, -0.4363F));

		PartDefinition bone3 = bone.addOrReplaceChild("bone3", CubeListBuilder.create(), PartPose.offset(-1.5F, -1.5F, 1.0F));

		PartDefinition leftspines_r1 = bone3.addOrReplaceChild("leftspines_r1", CubeListBuilder.create().texOffs(0, 9).addBox(0.0891F, -6.0019F, -9.0F, 0.0F, 6.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.1F, 0.0F, 0.0F, 0.0F, -0.4363F));

		PartDefinition bone4 = bone.addOrReplaceChild("bone4", CubeListBuilder.create(), PartPose.offset(1.5F, -1.5F, 1.0F));

		PartDefinition rightspines_r1 = bone4.addOrReplaceChild("rightspines_r1", CubeListBuilder.create().texOffs(0, 3).addBox(-0.0891F, -6.0019F, -9.0F, 0.0F, 6.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 0.1F, 0.0F, 0.0F, 0.0F, 0.4363F));

		PartDefinition bone2 = bone.addOrReplaceChild("bone2", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, -9.0F));

		PartDefinition head_r1 = bone2.addOrReplaceChild("head_r1", CubeListBuilder.create().texOffs(0, 0).addBox(-1.5F, -1.5F, -5.0F, 3.0F, 2.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.3491F, 0.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {

	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		bone.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}