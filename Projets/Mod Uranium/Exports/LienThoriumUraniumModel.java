// Made with Blockbench 5.2.3
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


public class LienThoriumUranium<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("modid", "lienthoriumuranium"), "main");
	private final ModelPart boss;
	private final ModelPart bassin;
	private final ModelPart torse;
	private final ModelPart plastron_g;
	private final ModelPart plastron_d;
	private final ModelPart noyau_fusion;
	private final ModelPart coeur_vert;
	private final ModelPart coeur_bleu;
	private final ModelPart anneau_vert;
	private final ModelPart anneau_bleu;
	private final ModelPart cristaux_noyau;
	private final ModelPart tete_pivot;
	private final ModelPart machoire;
	private final ModelPart debris_corne_g;
	private final ModelPart debris_corne_d;
	private final ModelPart dos;
	private final ModelPart debris_dos_1;
	private final ModelPart debris_dos_2;
	private final ModelPart debris_dos_3;
	private final ModelPart epaule_g;
	private final ModelPart debris_epaule_g;
	private final ModelPart bras_g_haut;
	private final ModelPart coude_g;
	private final ModelPart avant_bras_g;
	private final ModelPart canon_uranium;
	private final ModelPart bobines_canon;
	private final ModelPart ailettes_canon;
	private final ModelPart bouche_canon;
	private final ModelPart loc_bouche;
	private final ModelPart epaule_d;
	private final ModelPart debris_epaule_d;
	private final ModelPart bras_d_haut;
	private final ModelPart coude_d;
	private final ModelPart avant_bras_d;
	private final ModelPart pince_thorium;
	private final ModelPart doigt_haut;
	private final ModelPart doigt_bas;
	private final ModelPart loc_impact;
	private final ModelPart queue_1;
	private final ModelPart queue_2;
	private final ModelPart queue_3;
	private final ModelPart queue_4;
	private final ModelPart queue_5;
	private final ModelPart queue_6;
	private final ModelPart queue_pointe;
	private final ModelPart jambe_av_g;
	private final ModelPart debris_cuisse_av_g;
	private final ModelPart genou_av_g;
	private final ModelPart pied_av_g;
	private final ModelPart jambe_av_d;
	private final ModelPart debris_cuisse_av_d;
	private final ModelPart genou_av_d;
	private final ModelPart pied_av_d;
	private final ModelPart jambe_ar_g;
	private final ModelPart debris_cuisse_ar_g;
	private final ModelPart genou_ar_g;
	private final ModelPart pied_ar_g;
	private final ModelPart jambe_ar_d;
	private final ModelPart debris_cuisse_ar_d;
	private final ModelPart genou_ar_d;
	private final ModelPart pied_ar_d;
	private final ModelPart epave;

	public LienThoriumUranium(ModelPart root) {
		this.boss = root.getChild("boss");
		this.bassin = this.boss.getChild("bassin");
		this.torse = this.bassin.getChild("torse");
		this.plastron_g = this.torse.getChild("plastron_g");
		this.plastron_d = this.torse.getChild("plastron_d");
		this.noyau_fusion = this.torse.getChild("noyau_fusion");
		this.coeur_vert = this.noyau_fusion.getChild("coeur_vert");
		this.coeur_bleu = this.noyau_fusion.getChild("coeur_bleu");
		this.anneau_vert = this.noyau_fusion.getChild("anneau_vert");
		this.anneau_bleu = this.noyau_fusion.getChild("anneau_bleu");
		this.cristaux_noyau = this.noyau_fusion.getChild("cristaux_noyau");
		this.tete_pivot = this.torse.getChild("tete_pivot");
		this.machoire = this.tete_pivot.getChild("machoire");
		this.debris_corne_g = this.tete_pivot.getChild("debris_corne_g");
		this.debris_corne_d = this.tete_pivot.getChild("debris_corne_d");
		this.dos = this.torse.getChild("dos");
		this.debris_dos_1 = this.dos.getChild("debris_dos_1");
		this.debris_dos_2 = this.dos.getChild("debris_dos_2");
		this.debris_dos_3 = this.dos.getChild("debris_dos_3");
		this.epaule_g = this.torse.getChild("epaule_g");
		this.debris_epaule_g = this.epaule_g.getChild("debris_epaule_g");
		this.bras_g_haut = this.epaule_g.getChild("bras_g_haut");
		this.coude_g = this.bras_g_haut.getChild("coude_g");
		this.avant_bras_g = this.coude_g.getChild("avant_bras_g");
		this.canon_uranium = this.avant_bras_g.getChild("canon_uranium");
		this.bobines_canon = this.canon_uranium.getChild("bobines_canon");
		this.ailettes_canon = this.canon_uranium.getChild("ailettes_canon");
		this.bouche_canon = this.canon_uranium.getChild("bouche_canon");
		this.loc_bouche = this.bouche_canon.getChild("loc_bouche");
		this.epaule_d = this.torse.getChild("epaule_d");
		this.debris_epaule_d = this.epaule_d.getChild("debris_epaule_d");
		this.bras_d_haut = this.epaule_d.getChild("bras_d_haut");
		this.coude_d = this.bras_d_haut.getChild("coude_d");
		this.avant_bras_d = this.coude_d.getChild("avant_bras_d");
		this.pince_thorium = this.avant_bras_d.getChild("pince_thorium");
		this.doigt_haut = this.pince_thorium.getChild("doigt_haut");
		this.doigt_bas = this.pince_thorium.getChild("doigt_bas");
		this.loc_impact = this.pince_thorium.getChild("loc_impact");
		this.queue_1 = this.bassin.getChild("queue_1");
		this.queue_2 = this.queue_1.getChild("queue_2");
		this.queue_3 = this.queue_2.getChild("queue_3");
		this.queue_4 = this.queue_3.getChild("queue_4");
		this.queue_5 = this.queue_4.getChild("queue_5");
		this.queue_6 = this.queue_5.getChild("queue_6");
		this.queue_pointe = this.queue_6.getChild("queue_pointe");
		this.jambe_av_g = this.boss.getChild("jambe_av_g");
		this.debris_cuisse_av_g = this.jambe_av_g.getChild("debris_cuisse_av_g");
		this.genou_av_g = this.jambe_av_g.getChild("genou_av_g");
		this.pied_av_g = this.genou_av_g.getChild("pied_av_g");
		this.jambe_av_d = this.boss.getChild("jambe_av_d");
		this.debris_cuisse_av_d = this.jambe_av_d.getChild("debris_cuisse_av_d");
		this.genou_av_d = this.jambe_av_d.getChild("genou_av_d");
		this.pied_av_d = this.genou_av_d.getChild("pied_av_d");
		this.jambe_ar_g = this.boss.getChild("jambe_ar_g");
		this.debris_cuisse_ar_g = this.jambe_ar_g.getChild("debris_cuisse_ar_g");
		this.genou_ar_g = this.jambe_ar_g.getChild("genou_ar_g");
		this.pied_ar_g = this.genou_ar_g.getChild("pied_ar_g");
		this.jambe_ar_d = this.boss.getChild("jambe_ar_d");
		this.debris_cuisse_ar_d = this.jambe_ar_d.getChild("debris_cuisse_ar_d");
		this.genou_ar_d = this.jambe_ar_d.getChild("genou_ar_d");
		this.pied_ar_d = this.genou_ar_d.getChild("pied_ar_d");
		this.epave = this.boss.getChild("epave");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition boss = partdefinition.addOrReplaceChild("boss", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition bassin = boss.addOrReplaceChild("bassin", CubeListBuilder.create().texOffs(720, 77).addBox(-32.0F, -6.0F, -14.0F, 64.0F, 14.0F, 28.0F, new CubeDeformation(0.0F))
		.texOffs(248, 171).addBox(-34.0F, -4.0F, -16.0F, 68.0F, 6.0F, 32.0F, new CubeDeformation(0.0F))
		.texOffs(667, 286).addBox(-11.0F, -10.0F, -17.0F, 22.0F, 24.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(0, 344).addBox(-9.0F, -7.0F, -19.0F, 18.0F, 18.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(445, 386).addBox(-34.0F, -4.0F, -8.0F, 2.0F, 10.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(458, 386).addBox(32.0F, -4.0F, -8.0F, 2.0F, 10.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(905, 77).addBox(-34.0F, 4.0F, -14.0F, 6.0F, 14.0F, 28.0F, new CubeDeformation(0.0F))
		.texOffs(0, 128).addBox(28.0F, 4.0F, -14.0F, 6.0F, 14.0F, 28.0F, new CubeDeformation(0.0F))
		.texOffs(0, 402).addBox(-12.0F, -4.0F, 14.0F, 24.0F, 8.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -60.0F, 0.0F));

		PartDefinition torse = bassin.addOrReplaceChild("torse", CubeListBuilder.create().texOffs(0, 0).addBox(-21.0F, -50.0F, -13.0F, 42.0F, 50.0F, 26.0F, new CubeDeformation(0.0F))
		.texOffs(249, 367).addBox(-15.0F, -10.0F, -16.0F, 30.0F, 14.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(504, 0).addBox(-25.0F, -44.0F, -8.0F, 4.0F, 36.0F, 16.0F, new CubeDeformation(0.0F))
		.texOffs(545, 0).addBox(21.0F, -44.0F, -8.0F, 4.0F, 36.0F, 16.0F, new CubeDeformation(0.0F))
		.texOffs(449, 171).addBox(-34.0F, -52.0F, -12.0F, 13.0F, 14.0F, 24.0F, new CubeDeformation(0.0F))
		.texOffs(524, 171).addBox(21.0F, -52.0F, -12.0F, 13.0F, 14.0F, 24.0F, new CubeDeformation(0.0F))
		.texOffs(538, 212).addBox(-28.0F, -52.0F, -14.0F, 8.0F, 6.0F, 28.0F, new CubeDeformation(0.0F))
		.texOffs(611, 212).addBox(20.0F, -52.0F, -14.0F, 8.0F, 6.0F, 28.0F, new CubeDeformation(0.0F))
		.texOffs(137, 442).addBox(-20.0F, -9.0F, 14.0F, 20.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(184, 442).addBox(0.0F, -9.0F, 14.0F, 20.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(231, 442).addBox(-20.0F, -18.0F, 14.0F, 20.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(278, 442).addBox(0.0F, -18.0F, 14.0F, 20.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(325, 442).addBox(-20.0F, -27.0F, 14.0F, 20.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(372, 442).addBox(0.0F, -27.0F, 14.0F, 20.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(419, 442).addBox(-20.0F, -36.0F, 14.0F, 20.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(466, 442).addBox(0.0F, -36.0F, 14.0F, 20.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -6.0F, 0.0F));

		PartDefinition plastron_g = torse.addOrReplaceChild("plastron_g", CubeListBuilder.create().texOffs(662, 77).addBox(0.0F, -18.0F, -5.0F, 7.0F, 36.0F, 7.0F, new CubeDeformation(0.0F))
		.texOffs(599, 171).addBox(0.0F, -18.0F, -6.0F, 2.0F, 36.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(987, 286).addBox(3.0F, -12.0F, -6.0F, 2.0F, 24.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(649, 442).addBox(1.0F, -1.0F, -7.0F, 18.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(-22.0F, -26.0F, -14.0F));

		PartDefinition plastron_d = torse.addOrReplaceChild("plastron_d", CubeListBuilder.create().texOffs(691, 77).addBox(-7.0F, -18.0F, -5.0F, 7.0F, 36.0F, 7.0F, new CubeDeformation(0.0F))
		.texOffs(608, 171).addBox(-2.0F, -18.0F, -6.0F, 2.0F, 36.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(996, 286).addBox(-5.0F, -12.0F, -6.0F, 2.0F, 24.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(690, 442).addBox(-19.0F, -1.0F, -7.0F, 18.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(22.0F, -26.0F, -14.0F));

		PartDefinition noyau_fusion = torse.addOrReplaceChild("noyau_fusion", CubeListBuilder.create(), PartPose.offset(0.0F, -26.0F, -18.0F));

		PartDefinition coeur_vert = noyau_fusion.addOrReplaceChild("coeur_vert", CubeListBuilder.create().texOffs(48, 414).addBox(14.0F, 2.0F, -6.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(65, 414).addBox(14.0F, -2.0F, -6.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(82, 414).addBox(14.0F, -6.0F, -6.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(99, 414).addBox(10.0F, 6.0F, -10.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(116, 414).addBox(10.0F, 6.0F, -6.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(133, 414).addBox(10.0F, 2.0F, -10.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(150, 414).addBox(10.0F, 2.0F, -6.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(167, 414).addBox(10.0F, -2.0F, -14.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(184, 414).addBox(10.0F, -2.0F, -10.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(201, 414).addBox(10.0F, -2.0F, -6.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(218, 414).addBox(10.0F, -6.0F, -10.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(235, 414).addBox(10.0F, -6.0F, -6.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(252, 414).addBox(10.0F, -10.0F, -10.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(269, 414).addBox(10.0F, -10.0F, -6.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(286, 414).addBox(6.0F, 10.0F, -10.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(303, 414).addBox(6.0F, 10.0F, -6.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(320, 414).addBox(6.0F, 6.0F, -14.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(337, 414).addBox(6.0F, 6.0F, -10.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(354, 414).addBox(6.0F, 6.0F, -6.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(371, 414).addBox(6.0F, 2.0F, -14.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(388, 414).addBox(6.0F, 2.0F, -10.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(422, 414).addBox(6.0F, -2.0F, -14.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(439, 414).addBox(6.0F, -2.0F, -10.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(473, 414).addBox(6.0F, -6.0F, -14.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(490, 414).addBox(6.0F, -6.0F, -10.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(524, 414).addBox(6.0F, -10.0F, -14.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(541, 414).addBox(6.0F, -10.0F, -10.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(558, 414).addBox(6.0F, -10.0F, -6.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(575, 414).addBox(6.0F, -14.0F, -10.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(592, 414).addBox(6.0F, -14.0F, -6.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(609, 414).addBox(2.0F, 14.0F, -6.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(626, 414).addBox(2.0F, 10.0F, -10.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(643, 414).addBox(2.0F, 10.0F, -6.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(660, 414).addBox(2.0F, 6.0F, -14.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(677, 414).addBox(2.0F, 6.0F, -10.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(711, 414).addBox(2.0F, 2.0F, -18.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(728, 414).addBox(2.0F, 2.0F, -14.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(779, 414).addBox(2.0F, -2.0F, -18.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(796, 414).addBox(2.0F, -2.0F, -14.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(847, 414).addBox(2.0F, -6.0F, -18.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(864, 414).addBox(2.0F, -6.0F, -14.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(915, 414).addBox(2.0F, -10.0F, -14.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(932, 414).addBox(2.0F, -10.0F, -10.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(966, 414).addBox(2.0F, -14.0F, -10.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(983, 414).addBox(2.0F, -14.0F, -6.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(1000, 414).addBox(2.0F, -18.0F, -6.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(0, 424).addBox(-2.0F, 14.0F, -6.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(17, 424).addBox(-2.0F, 10.0F, -14.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(34, 424).addBox(-2.0F, 10.0F, -10.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(51, 424).addBox(-2.0F, 10.0F, -6.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(68, 424).addBox(-2.0F, 6.0F, -14.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(85, 424).addBox(-2.0F, 6.0F, -10.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(119, 424).addBox(-2.0F, 2.0F, -18.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(136, 424).addBox(-2.0F, 2.0F, -14.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(187, 424).addBox(-2.0F, -2.0F, -18.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(204, 424).addBox(-2.0F, -2.0F, -14.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(255, 424).addBox(-2.0F, -6.0F, -18.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(272, 424).addBox(-2.0F, -6.0F, -14.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(323, 424).addBox(-2.0F, -10.0F, -14.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(340, 424).addBox(-2.0F, -10.0F, -10.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(374, 424).addBox(-2.0F, -14.0F, -14.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(391, 424).addBox(-2.0F, -14.0F, -10.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(408, 424).addBox(-2.0F, -14.0F, -6.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(425, 424).addBox(-2.0F, -18.0F, -6.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(442, 424).addBox(-6.0F, 14.0F, -6.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(459, 424).addBox(-6.0F, 10.0F, -10.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(476, 424).addBox(-6.0F, 10.0F, -6.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(493, 424).addBox(-6.0F, 6.0F, -14.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(510, 424).addBox(-6.0F, 6.0F, -10.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(544, 424).addBox(-6.0F, 2.0F, -18.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(561, 424).addBox(-6.0F, 2.0F, -14.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(612, 424).addBox(-6.0F, -2.0F, -18.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(629, 424).addBox(-6.0F, -2.0F, -14.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(680, 424).addBox(-6.0F, -6.0F, -18.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(697, 424).addBox(-6.0F, -6.0F, -14.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(748, 424).addBox(-6.0F, -10.0F, -14.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(765, 424).addBox(-6.0F, -10.0F, -10.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(799, 424).addBox(-6.0F, -14.0F, -10.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(816, 424).addBox(-6.0F, -14.0F, -6.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(833, 424).addBox(-6.0F, -18.0F, -6.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(850, 424).addBox(-10.0F, 10.0F, -10.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(867, 424).addBox(-10.0F, 10.0F, -6.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(884, 424).addBox(-10.0F, 6.0F, -14.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(901, 424).addBox(-10.0F, 6.0F, -10.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(918, 424).addBox(-10.0F, 6.0F, -6.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(935, 424).addBox(-10.0F, 2.0F, -14.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(952, 424).addBox(-10.0F, 2.0F, -10.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(986, 424).addBox(-10.0F, -2.0F, -14.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(1003, 424).addBox(-10.0F, -2.0F, -10.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(17, 433).addBox(-10.0F, -6.0F, -14.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(34, 433).addBox(-10.0F, -6.0F, -10.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(68, 433).addBox(-10.0F, -10.0F, -14.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(85, 433).addBox(-10.0F, -10.0F, -10.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(102, 433).addBox(-10.0F, -10.0F, -6.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(119, 433).addBox(-10.0F, -14.0F, -10.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(136, 433).addBox(-10.0F, -14.0F, -6.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(153, 433).addBox(-14.0F, 6.0F, -10.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(170, 433).addBox(-14.0F, 6.0F, -6.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(187, 433).addBox(-14.0F, 2.0F, -10.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(204, 433).addBox(-14.0F, 2.0F, -6.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(221, 433).addBox(-14.0F, -2.0F, -14.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(238, 433).addBox(-14.0F, -2.0F, -10.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(255, 433).addBox(-14.0F, -2.0F, -6.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(272, 433).addBox(-14.0F, -6.0F, -10.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(289, 433).addBox(-14.0F, -6.0F, -6.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(306, 433).addBox(-14.0F, -10.0F, -10.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(323, 433).addBox(-14.0F, -10.0F, -6.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(340, 433).addBox(-18.0F, 2.0F, -6.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(357, 433).addBox(-18.0F, -2.0F, -6.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(374, 433).addBox(-18.0F, -6.0F, -6.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(391, 433).addBox(-15.0F, -5.0F, -15.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(425, 433).addBox(-6.0F, -15.0F, -15.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(459, 433).addBox(-13.0F, 8.0F, -14.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(493, 433).addBox(-11.0F, -11.0F, -17.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(527, 433).addBox(-2.0F, -2.0F, -21.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(561, 433).addBox(15.0F, -4.0F, -11.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(595, 433).addBox(5.0F, -16.0F, -13.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(629, 433).addBox(12.0F, 6.0F, -12.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition coeur_bleu = noyau_fusion.addOrReplaceChild("coeur_bleu", CubeListBuilder.create().texOffs(405, 414).addBox(6.0F, 2.0F, -6.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(456, 414).addBox(6.0F, -2.0F, -6.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(507, 414).addBox(6.0F, -6.0F, -6.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(694, 414).addBox(2.0F, 6.0F, -6.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(745, 414).addBox(2.0F, 2.0F, -10.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(762, 414).addBox(2.0F, 2.0F, -6.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(813, 414).addBox(2.0F, -2.0F, -10.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(830, 414).addBox(2.0F, -2.0F, -6.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(881, 414).addBox(2.0F, -6.0F, -10.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(898, 414).addBox(2.0F, -6.0F, -6.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(949, 414).addBox(2.0F, -10.0F, -6.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(102, 424).addBox(-2.0F, 6.0F, -6.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(153, 424).addBox(-2.0F, 2.0F, -10.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(170, 424).addBox(-2.0F, 2.0F, -6.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(221, 424).addBox(-2.0F, -2.0F, -10.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(238, 424).addBox(-2.0F, -2.0F, -6.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(289, 424).addBox(-2.0F, -6.0F, -10.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(306, 424).addBox(-2.0F, -6.0F, -6.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(357, 424).addBox(-2.0F, -10.0F, -6.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(527, 424).addBox(-6.0F, 6.0F, -6.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(578, 424).addBox(-6.0F, 2.0F, -10.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(595, 424).addBox(-6.0F, 2.0F, -6.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(646, 424).addBox(-6.0F, -2.0F, -10.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(663, 424).addBox(-6.0F, -2.0F, -6.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(714, 424).addBox(-6.0F, -6.0F, -10.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(731, 424).addBox(-6.0F, -6.0F, -6.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(782, 424).addBox(-6.0F, -10.0F, -6.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(969, 424).addBox(-10.0F, 2.0F, -6.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(0, 433).addBox(-10.0F, -2.0F, -6.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(51, 433).addBox(-10.0F, -6.0F, -6.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(408, 433).addBox(11.0F, -6.0F, -15.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(442, 433).addBox(3.0F, 11.0F, -15.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(476, 433).addBox(9.0F, -12.0F, -14.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(510, 433).addBox(7.0F, 6.0F, -16.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(544, 433).addBox(-18.0F, 1.0F, -11.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(578, 433).addBox(-9.0F, 12.0F, -13.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(612, 433).addBox(-16.0F, -10.0F, -12.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition anneau_vert = noyau_fusion.addOrReplaceChild("anneau_vert", CubeListBuilder.create().texOffs(420, 402).addBox(-24.0F, -2.0F, -8.0F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(441, 402).addBox(-18.0F, -18.0F, -8.0F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(462, 402).addBox(-2.0F, -24.0F, -8.0F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(483, 402).addBox(14.0F, -18.0F, -8.0F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(504, 402).addBox(20.0F, -2.0F, -8.0F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(525, 402).addBox(14.0F, 14.0F, -8.0F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(546, 402).addBox(-2.0F, 20.0F, -8.0F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(567, 402).addBox(-18.0F, 14.0F, -8.0F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition anneau_bleu = noyau_fusion.addOrReplaceChild("anneau_bleu", CubeListBuilder.create().texOffs(646, 433).addBox(-28.0F, -13.0F, -12.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(663, 433).addBox(-13.0F, -28.0F, -12.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(680, 433).addBox(9.0F, -28.0F, -12.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(697, 433).addBox(24.0F, -13.0F, -12.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(714, 433).addBox(24.0F, 9.0F, -12.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(731, 433).addBox(9.0F, 24.0F, -12.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(748, 433).addBox(-13.0F, 24.0F, -12.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(765, 433).addBox(-28.0F, 9.0F, -12.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition cristaux_noyau = noyau_fusion.addOrReplaceChild("cristaux_noyau", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition cristal_noyau_2_r1 = cristaux_noyau.addOrReplaceChild("cristal_noyau_2_r1", CubeListBuilder.create().texOffs(333, 367).addBox(-2.0F, -6.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 22.0F, -4.0F, -0.1745F, 0.0F, 0.0F));

		PartDefinition cristal_noyau_1_r1 = cristaux_noyau.addOrReplaceChild("cristal_noyau_1_r1", CubeListBuilder.create().texOffs(316, 367).addBox(-2.0F, -6.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -22.0F, -4.0F, -0.1745F, 0.0F, 0.0F));

		PartDefinition tete_pivot = torse.addOrReplaceChild("tete_pivot", CubeListBuilder.create().texOffs(367, 344).addBox(-7.0F, -2.0F, -4.0F, 14.0F, 10.0F, 11.0F, new CubeDeformation(0.0F))
		.texOffs(69, 128).addBox(-14.0F, -20.0F, -12.0F, 28.0F, 20.0F, 22.0F, new CubeDeformation(0.0F))
		.texOffs(588, 402).addBox(-13.0F, -6.0F, -14.0F, 26.0F, 8.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(543, 442).addBox(-14.0F, -13.0F, -14.0F, 28.0F, 3.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(1000, 402).addBox(-4.0F, -20.0F, -14.0F, 8.0F, 7.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(471, 386).addBox(-18.0F, -6.0F, -12.0F, 4.0F, 8.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(492, 386).addBox(14.0F, -6.0F, -12.0F, 4.0F, 8.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(811, 344).addBox(-16.0F, -15.0F, -4.0F, 2.0F, 10.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(832, 344).addBox(14.0F, -15.0F, -4.0F, 2.0F, 10.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(558, 317).addBox(-3.0F, -25.0F, -10.0F, 6.0F, 5.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -50.0F, -2.0F));

		PartDefinition cristal_tete_d_r1 = tete_pivot.addOrReplaceChild("cristal_tete_d_r1", CubeListBuilder.create().texOffs(530, 386).addBox(-2.0F, -5.0F, -2.0F, 4.0F, 10.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.0F, -7.0F, 1.0F, 0.0F, 0.0F, 0.4363F));

		PartDefinition cristal_tete_g_r1 = tete_pivot.addOrReplaceChild("cristal_tete_g_r1", CubeListBuilder.create().texOffs(513, 386).addBox(-2.0F, -5.0F, -2.0F, 4.0F, 10.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.0F, -7.0F, 1.0F, 0.0F, 0.0F, -0.4363F));

		PartDefinition oeil_d_r1 = tete_pivot.addOrReplaceChild("oeil_d_r1", CubeListBuilder.create().texOffs(825, 433).addBox(-2.5F, -2.0F, -1.5F, 5.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.5F, -9.0F, -13.5F, 0.0F, 0.0F, 0.2618F));

		PartDefinition oeil_g_r1 = tete_pivot.addOrReplaceChild("oeil_g_r1", CubeListBuilder.create().texOffs(808, 433).addBox(-2.5F, -2.0F, -1.5F, 5.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.5F, -9.0F, -13.5F, 0.0F, 0.0F, -0.2618F));

		PartDefinition machoire = tete_pivot.addOrReplaceChild("machoire", CubeListBuilder.create().texOffs(742, 344).addBox(-11.0F, 3.0F, -9.0F, 22.0F, 7.0F, 12.0F, new CubeDeformation(0.0F))
		.texOffs(0, 414).addBox(-5.0F, 9.0F, -11.0F, 10.0F, 4.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(604, 442).addBox(7.0F, 2.0F, -10.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(613, 442).addBox(3.0F, 2.0F, -10.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(622, 442).addBox(-1.0F, 2.0F, -10.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(631, 442).addBox(-5.0F, 2.0F, -10.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(640, 442).addBox(-9.0F, 2.0F, -10.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(55, 402).addBox(-14.0F, 5.0F, -6.0F, 3.0F, 6.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(72, 402).addBox(11.0F, 5.0F, -6.0F, 3.0F, 6.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -4.0F, -6.0F));

		PartDefinition debris_corne_g = tete_pivot.addOrReplaceChild("debris_corne_g", CubeListBuilder.create().texOffs(350, 367).addBox(-8.0F, -2.0F, -4.0F, 6.0F, 8.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(408, 367).addBox(-12.0F, -8.0F, -4.0F, 6.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(-12.0F, -18.0F, -2.0F));

		PartDefinition corne_5_g_r1 = debris_corne_g.addOrReplaceChild("corne_5_g_r1", CubeListBuilder.create().texOffs(89, 402).addBox(-2.5F, -2.5F, -3.0F, 5.0F, 5.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.5F, -18.5F, 0.0F, 0.0F, 0.0F, 0.5236F));

		PartDefinition corne_4_g_r1 = debris_corne_g.addOrReplaceChild("corne_4_g_r1", CubeListBuilder.create().texOffs(547, 386).addBox(-3.0F, -3.0F, -4.0F, 6.0F, 6.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.0F, -15.0F, 0.0F, 0.0F, 0.0F, 0.2094F));

		PartDefinition corne_3_g_r1 = debris_corne_g.addOrReplaceChild("corne_3_g_r1", CubeListBuilder.create().texOffs(466, 367).addBox(-3.0F, -4.0F, -4.0F, 6.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.0F, -10.0F, 0.0F, 0.0F, 0.0F, -0.0873F));

		PartDefinition debris_corne_d = tete_pivot.addOrReplaceChild("debris_corne_d", CubeListBuilder.create().texOffs(379, 367).addBox(2.0F, -2.0F, -4.0F, 6.0F, 8.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(437, 367).addBox(6.0F, -8.0F, -4.0F, 6.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(12.0F, -18.0F, -2.0F));

		PartDefinition corne_5_d_r1 = debris_corne_d.addOrReplaceChild("corne_5_d_r1", CubeListBuilder.create().texOffs(112, 402).addBox(-2.5F, -2.5F, -3.0F, 5.0F, 5.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5F, -18.5F, 0.0F, 0.0F, 0.0F, -0.5236F));

		PartDefinition corne_4_d_r1 = debris_corne_d.addOrReplaceChild("corne_4_d_r1", CubeListBuilder.create().texOffs(576, 386).addBox(-3.0F, -3.0F, -4.0F, 6.0F, 6.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.0F, -15.0F, 0.0F, 0.0F, 0.0F, -0.2094F));

		PartDefinition corne_3_d_r1 = debris_corne_d.addOrReplaceChild("corne_3_d_r1", CubeListBuilder.create().texOffs(495, 367).addBox(-3.0F, -4.0F, -4.0F, 6.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.0F, -10.0F, 0.0F, 0.0F, 0.0F, 0.0873F));

		PartDefinition dos = torse.addOrReplaceChild("dos", CubeListBuilder.create().texOffs(170, 128).addBox(-12.0F, -16.0F, 1.0F, 24.0F, 38.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(617, 171).addBox(-5.0F, -14.0F, 3.0F, 10.0F, 34.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(806, 286).addBox(-2.0F, -10.0F, 6.0F, 4.0F, 26.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(308, 251).addBox(-17.0F, -8.0F, 1.0F, 5.0F, 26.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(331, 251).addBox(12.0F, -8.0F, 1.0F, 5.0F, 26.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(513, 442).addBox(-16.0F, -8.0F, 2.0F, 3.0F, 2.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(528, 442).addBox(13.0F, -8.0F, 2.0F, 3.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -28.0F, 12.0F));

		PartDefinition debris_dos_1 = dos.addOrReplaceChild("debris_dos_1", CubeListBuilder.create(), PartPose.offset(-14.0F, -16.0F, 0.0F));

		PartDefinition cristal_dos_3_r1 = debris_dos_1.addOrReplaceChild("cristal_dos_3_r1", CubeListBuilder.create().texOffs(743, 286).addBox(-2.5F, -12.0F, -2.5F, 5.0F, 24.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.5F, -8.0F, 3.5F, -0.5236F, 0.0F, -0.1396F));

		PartDefinition cristal_dos_2_r1 = debris_dos_1.addOrReplaceChild("cristal_dos_2_r1", CubeListBuilder.create().texOffs(945, 286).addBox(-2.5F, -11.0F, -2.5F, 5.0F, 22.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.5F, 5.0F, 3.5F, -0.3491F, 0.0F, -0.6109F));

		PartDefinition cristal_dos_1_r1 = debris_dos_1.addOrReplaceChild("cristal_dos_1_r1", CubeListBuilder.create().texOffs(722, 286).addBox(-2.5F, -12.0F, -2.5F, 5.0F, 24.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5F, -4.0F, 3.5F, -0.4363F, 0.0F, -0.3491F));

		PartDefinition debris_dos_2 = dos.addOrReplaceChild("debris_dos_2", CubeListBuilder.create(), PartPose.offset(14.0F, -16.0F, 0.0F));

		PartDefinition cristal_dos_6_r1 = debris_dos_2.addOrReplaceChild("cristal_dos_6_r1", CubeListBuilder.create().texOffs(785, 286).addBox(-2.5F, -12.0F, -2.5F, 5.0F, 24.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.5F, -8.0F, 3.5F, -0.5236F, 0.0F, 0.1396F));

		PartDefinition cristal_dos_5_r1 = debris_dos_2.addOrReplaceChild("cristal_dos_5_r1", CubeListBuilder.create().texOffs(966, 286).addBox(-2.5F, -11.0F, -2.5F, 5.0F, 22.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.5F, 5.0F, 3.5F, -0.3491F, 0.0F, 0.6109F));

		PartDefinition cristal_dos_4_r1 = debris_dos_2.addOrReplaceChild("cristal_dos_4_r1", CubeListBuilder.create().texOffs(764, 286).addBox(-2.5F, -12.0F, -2.5F, 5.0F, 24.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5F, -4.0F, 3.5F, -0.4363F, 0.0F, 0.3491F));

		PartDefinition debris_dos_3 = dos.addOrReplaceChild("debris_dos_3", CubeListBuilder.create(), PartPose.offset(0.0F, -18.0F, 0.0F));

		PartDefinition cristal_dos_7_r1 = debris_dos_3.addOrReplaceChild("cristal_dos_7_r1", CubeListBuilder.create().texOffs(684, 212).addBox(-3.0F, -14.0F, -3.0F, 6.0F, 28.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -10.0F, 4.0F, -0.4363F, 0.0F, 0.0F));

		PartDefinition epaule_g = torse.addOrReplaceChild("epaule_g", CubeListBuilder.create(), PartPose.offset(-36.0F, -68.0F, 0.0F));

		PartDefinition debris_epaule_g = epaule_g.addOrReplaceChild("debris_epaule_g", CubeListBuilder.create().texOffs(82, 251).addBox(-14.0F, -10.0F, -14.0F, 28.0F, 5.0F, 28.0F, new CubeDeformation(0.0F))
		.texOffs(706, 367).addBox(-8.0F, -13.0F, -6.0F, 16.0F, 3.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition cristal_epaule_g4_r1 = debris_epaule_g.addOrReplaceChild("cristal_epaule_g4_r1", CubeListBuilder.create().texOffs(524, 367).addBox(-2.5F, -5.0F, -3.0F, 5.0F, 10.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.5F, -15.0F, -1.0F, 0.0F, 0.0F, 0.2094F));

		PartDefinition cristal_epaule_g3_r1 = debris_epaule_g.addOrReplaceChild("cristal_epaule_g3_r1", CubeListBuilder.create().texOffs(795, 386).addBox(-2.5F, -4.0F, -2.5F, 5.0F, 8.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.5F, -14.0F, -4.5F, 0.1396F, 0.0F, -0.5236F));

		PartDefinition cristal_epaule_g2_r1 = debris_epaule_g.addOrReplaceChild("cristal_epaule_g2_r1", CubeListBuilder.create().texOffs(853, 344).addBox(-3.0F, -6.0F, -3.0F, 6.0F, 12.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, -16.0F, 5.0F, -0.1745F, 0.0F, -0.384F));

		PartDefinition cristal_epaule_g1_r1 = debris_epaule_g.addOrReplaceChild("cristal_epaule_g1_r1", CubeListBuilder.create().texOffs(45, 344).addBox(-3.0F, -8.0F, -3.0F, 6.0F, 16.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.0F, -18.0F, -2.0F, 0.0F, 0.0F, -0.1745F));

		PartDefinition bras_g_haut = epaule_g.addOrReplaceChild("bras_g_haut", CubeListBuilder.create().texOffs(230, 0).addBox(-11.0F, -5.0F, -11.0F, 22.0F, 44.0F, 22.0F, new CubeDeformation(0.0F))
		.texOffs(611, 0).addBox(9.0F, -6.0F, -13.0F, 4.0F, 46.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(628, 0).addBox(-13.0F, -6.0F, -13.0F, 4.0F, 46.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(645, 0).addBox(9.0F, -6.0F, 9.0F, 4.0F, 46.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(662, 0).addBox(-13.0F, -6.0F, 9.0F, 4.0F, 46.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(0, 286).addBox(-13.0F, 36.0F, -13.0F, 26.0F, 4.0F, 26.0F, new CubeDeformation(0.0F))
		.texOffs(105, 286).addBox(-13.0F, -5.0F, -13.0F, 26.0F, 4.0F, 26.0F, new CubeDeformation(0.0F))
		.texOffs(878, 344).addBox(-6.0F, 12.0F, -15.0F, 12.0F, 14.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(645, 402).addBox(-8.0F, 28.0F, -13.0F, 16.0F, 8.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(763, 367).addBox(-12.0F, 29.0F, -6.0F, 1.0F, 3.0F, 12.0F, new CubeDeformation(0.0F))
		.texOffs(817, 367).addBox(-12.0F, 20.0F, -6.0F, 1.0F, 3.0F, 12.0F, new CubeDeformation(0.0F))
		.texOffs(871, 367).addBox(-12.0F, 11.0F, -6.0F, 1.0F, 3.0F, 12.0F, new CubeDeformation(0.0F))
		.texOffs(925, 367).addBox(-12.0F, 2.0F, -6.0F, 1.0F, 3.0F, 12.0F, new CubeDeformation(0.0F))
		.texOffs(709, 212).addBox(13.0F, -1.0F, -2.0F, 2.0F, 30.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(646, 171).addBox(13.0F, -2.0F, -8.0F, 2.0F, 36.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition coude_g = bras_g_haut.addOrReplaceChild("coude_g", CubeListBuilder.create().texOffs(210, 286).addBox(-10.0F, -2.0F, -10.0F, 20.0F, 10.0F, 20.0F, new CubeDeformation(0.0F))
		.texOffs(225, 317).addBox(-12.0F, -6.0F, -4.0F, 2.0F, 16.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(246, 317).addBox(-12.0F, -2.0F, -8.0F, 2.0F, 8.0F, 16.0F, new CubeDeformation(0.0F))
		.texOffs(782, 433).addBox(-14.0F, -1.0F, -2.0F, 2.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 38.0F, 0.0F, 0.0F, 0.0F, 0.6109F));

		PartDefinition avant_bras_g = coude_g.addOrReplaceChild("avant_bras_g", CubeListBuilder.create().texOffs(679, 0).addBox(-12.0F, 4.0F, -12.0F, 24.0F, 26.0F, 24.0F, new CubeDeformation(0.0F))
		.texOffs(354, 251).addBox(-13.0F, 6.0F, -13.0F, 26.0F, 6.0F, 26.0F, new CubeDeformation(0.0F))
		.texOffs(291, 286).addBox(-13.0F, 24.0F, -13.0F, 26.0F, 4.0F, 26.0F, new CubeDeformation(0.0F))
		.texOffs(523, 344).addBox(8.0F, 8.0F, -14.0F, 2.0F, 18.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(532, 344).addBox(-10.0F, 8.0F, -14.0F, 2.0F, 18.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(979, 367).addBox(-6.0F, 10.0F, -15.0F, 12.0F, 12.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition cristal_reacteur_g_r1 = avant_bras_g.addOrReplaceChild("cristal_reacteur_g_r1", CubeListBuilder.create().texOffs(70, 344).addBox(-2.5F, -8.0F, -3.0F, 5.0F, 16.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-12.5F, 4.0F, -1.0F, 0.0F, 0.0F, -0.3142F));

		PartDefinition canon_uranium = avant_bras_g.addOrReplaceChild("canon_uranium", CubeListBuilder.create().texOffs(319, 0).addBox(-7.0F, -10.0F, -38.0F, 14.0F, 16.0F, 44.0F, new CubeDeformation(0.0F))
		.texOffs(722, 212).addBox(-9.0F, -14.0F, -32.0F, 18.0F, 4.0F, 30.0F, new CubeDeformation(0.0F))
		.texOffs(655, 171).addBox(-13.0F, -8.0F, -28.0F, 4.0F, 12.0F, 26.0F, new CubeDeformation(0.0F))
		.texOffs(716, 171).addBox(9.0F, -8.0F, -28.0F, 4.0F, 12.0F, 26.0F, new CubeDeformation(0.0F))
		.texOffs(777, 171).addBox(-4.0F, 6.0F, -32.0F, 8.0F, 4.0F, 34.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 26.0F, -12.0F));

		PartDefinition bobines_canon = canon_uranium.addOrReplaceChild("bobines_canon", CubeListBuilder.create().texOffs(607, 317).addBox(-10.0F, -10.0F, -12.0F, 20.0F, 20.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(654, 317).addBox(-10.0F, -10.0F, -4.0F, 20.0F, 20.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(701, 317).addBox(-10.0F, -10.0F, 4.0F, 20.0F, 20.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -2.0F, -18.0F));

		PartDefinition ailettes_canon = canon_uranium.addOrReplaceChild("ailettes_canon", CubeListBuilder.create().texOffs(283, 317).addBox(-1.0F, -17.0F, -10.0F, 2.0F, 8.0F, 16.0F, new CubeDeformation(0.0F))
		.texOffs(320, 317).addBox(-1.0F, 9.0F, -10.0F, 2.0F, 8.0F, 16.0F, new CubeDeformation(0.0F))
		.texOffs(911, 344).addBox(-16.0F, -1.0F, -10.0F, 7.0F, 2.0F, 16.0F, new CubeDeformation(0.0F))
		.texOffs(958, 344).addBox(9.0F, -1.0F, -10.0F, 7.0F, 2.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -2.0F, -18.0F));

		PartDefinition bouche_canon = canon_uranium.addOrReplaceChild("bouche_canon", CubeListBuilder.create().texOffs(748, 317).addBox(-9.0F, -9.0F, -2.0F, 18.0F, 18.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(0, 367).addBox(-7.0F, -7.0F, -4.0F, 14.0F, 14.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(842, 433).addBox(-11.0F, 7.0F, 3.0F, 22.0F, 4.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(893, 433).addBox(-11.0F, -11.0F, 3.0F, 22.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -2.0F, -38.0F));

		PartDefinition loc_bouche = bouche_canon.addOrReplaceChild("loc_bouche", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, -5.0F));

		PartDefinition epaule_d = torse.addOrReplaceChild("epaule_d", CubeListBuilder.create(), PartPose.offsetAndRotation(32.0F, -68.0F, 0.0F, 0.0F, 0.0F, -0.384F));

		PartDefinition debris_epaule_d = epaule_d.addOrReplaceChild("debris_epaule_d", CubeListBuilder.create().texOffs(195, 251).addBox(-14.0F, -10.0F, -14.0F, 28.0F, 5.0F, 28.0F, new CubeDeformation(0.0F))
		.texOffs(0, 386).addBox(-4.0F, -13.0F, -6.0F, 16.0F, 3.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition cristal_epaule_d4_r1 = debris_epaule_d.addOrReplaceChild("cristal_epaule_d4_r1", CubeListBuilder.create().texOffs(37, 367).addBox(-2.5F, -6.0F, -3.0F, 5.0F, 12.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.5F, -16.0F, -1.0F, 0.0F, 0.0F, -0.2094F));

		PartDefinition cristal_epaule_d3_r1 = debris_epaule_d.addOrReplaceChild("cristal_epaule_d3_r1", CubeListBuilder.create().texOffs(57, 386).addBox(-2.5F, -5.0F, -2.5F, 5.0F, 10.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.5F, -15.0F, -4.5F, 0.1396F, 0.0F, 0.5236F));

		PartDefinition cristal_epaule_d2_r1 = debris_epaule_d.addOrReplaceChild("cristal_epaule_d2_r1", CubeListBuilder.create().texOffs(541, 344).addBox(-3.0F, -7.0F, -3.0F, 6.0F, 14.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.0F, -17.0F, 5.0F, -0.1745F, 0.0F, 0.384F));

		PartDefinition cristal_epaule_d1_r1 = debris_epaule_d.addOrReplaceChild("cristal_epaule_d1_r1", CubeListBuilder.create().texOffs(357, 317).addBox(-3.0F, -9.0F, -3.0F, 6.0F, 18.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.0F, -19.0F, -2.0F, 0.0F, 0.0F, 0.1745F));

		PartDefinition bras_d_haut = epaule_d.addOrReplaceChild("bras_d_haut", CubeListBuilder.create().texOffs(790, 367).addBox(15.0F, 27.0F, -6.0F, 1.0F, 3.0F, 12.0F, new CubeDeformation(0.0F))
		.texOffs(844, 367).addBox(15.0F, 18.0F, -6.0F, 1.0F, 3.0F, 12.0F, new CubeDeformation(0.0F))
		.texOffs(898, 367).addBox(15.0F, 9.0F, -6.0F, 1.0F, 3.0F, 12.0F, new CubeDeformation(0.0F))
		.texOffs(952, 367).addBox(15.0F, 0.0F, -6.0F, 1.0F, 3.0F, 12.0F, new CubeDeformation(0.0F))
		.texOffs(137, 0).addBox(-11.0F, -5.0F, -11.0F, 24.0F, 54.0F, 22.0F, new CubeDeformation(0.0F))
		.texOffs(436, 0).addBox(-13.0F, -6.0F, -13.0F, 4.0F, 56.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(453, 0).addBox(9.0F, -6.0F, -13.0F, 4.0F, 56.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(470, 0).addBox(-13.0F, -6.0F, 9.0F, 4.0F, 56.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(487, 0).addBox(9.0F, -6.0F, 9.0F, 4.0F, 56.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(396, 286).addBox(-13.0F, 46.0F, -13.0F, 26.0F, 4.0F, 26.0F, new CubeDeformation(0.0F))
		.texOffs(501, 286).addBox(-13.0F, -5.0F, -13.0F, 26.0F, 4.0F, 26.0F, new CubeDeformation(0.0F))
		.texOffs(566, 344).addBox(-5.0F, 14.0F, -15.0F, 12.0F, 16.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(547, 367).addBox(-3.0F, 32.0F, -13.0F, 8.0F, 14.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(586, 0).addBox(13.0F, 2.0F, -5.0F, 2.0F, 42.0F, 10.0F, new CubeDeformation(0.0F))
		.texOffs(605, 386).addBox(-9.0F, 0.0F, -13.0F, 20.0F, 12.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(819, 212).addBox(-11.0F, -1.0F, -2.0F, 2.0F, 30.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(862, 171).addBox(-11.0F, -2.0F, -8.0F, 2.0F, 36.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition coude_d = bras_d_haut.addOrReplaceChild("coude_d", CubeListBuilder.create().texOffs(351, 212).addBox(-12.0F, -4.0F, -12.0F, 24.0F, 12.0F, 24.0F, new CubeDeformation(0.0F))
		.texOffs(816, 386).addBox(-6.0F, -4.0F, -15.0F, 12.0F, 10.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(382, 317).addBox(12.0F, -6.0F, -4.0F, 6.0F, 16.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(411, 317).addBox(12.0F, -2.0F, -8.0F, 6.0F, 8.0F, 16.0F, new CubeDeformation(0.0F))
		.texOffs(795, 433).addBox(18.0F, -1.0F, -2.0F, 2.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 48.0F, 0.0F, 0.0F, 0.0F, 0.2443F));

		PartDefinition avant_bras_d = coude_d.addOrReplaceChild("avant_bras_d", CubeListBuilder.create().texOffs(459, 251).addBox(-10.0F, 2.0F, -10.0F, 20.0F, 12.0F, 20.0F, new CubeDeformation(0.0F))
		.texOffs(136, 317).addBox(-11.0F, 7.0F, -11.0F, 22.0F, 3.0F, 22.0F, new CubeDeformation(0.0F))
		.texOffs(905, 386).addBox(10.0F, 2.0F, -3.0F, 5.0F, 6.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(682, 402).addBox(11.0F, 8.0F, -2.0F, 4.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition cristal_reacteur_d_r1 = avant_bras_d.addOrReplaceChild("cristal_reacteur_d_r1", CubeListBuilder.create().texOffs(93, 344).addBox(-2.0F, -8.0F, -3.0F, 4.0F, 16.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.0F, 2.0F, -1.0F, 0.0F, 0.0F, 0.3491F));

		PartDefinition pince_thorium = avant_bras_d.addOrReplaceChild("pince_thorium", CubeListBuilder.create().texOffs(456, 317).addBox(-5.0F, -2.0F, -8.0F, 10.0F, 8.0F, 16.0F, new CubeDeformation(0.0F))
		.texOffs(832, 212).addBox(-8.0F, 4.0F, -10.0F, 16.0F, 14.0F, 20.0F, new CubeDeformation(0.0F))
		.texOffs(114, 344).addBox(8.0F, 6.0F, -8.0F, 4.0F, 6.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 14.0F, 0.0F));

		PartDefinition griffe_ext_2_r1 = pince_thorium.addOrReplaceChild("griffe_ext_2_r1", CubeListBuilder.create().texOffs(58, 317).addBox(-3.0F, -10.0F, -3.0F, 6.0F, 20.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.0F, 20.0F, 9.0F, 0.0F, 0.0F, 0.3491F));

		PartDefinition griffe_ext_1_r1 = pince_thorium.addOrReplaceChild("griffe_ext_1_r1", CubeListBuilder.create().texOffs(33, 317).addBox(-3.0F, -10.0F, -3.0F, 6.0F, 20.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.0F, 18.0F, -9.0F, 0.0F, 0.0F, 0.3491F));

		PartDefinition cristal_paume_2_r1 = pince_thorium.addOrReplaceChild("cristal_paume_2_r1", CubeListBuilder.create().texOffs(928, 386).addBox(-2.0F, -4.0F, -2.0F, 4.0F, 8.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 4.0F, 0.0F, 0.0F, -0.2618F));

		PartDefinition cristal_paume_1_r1 = pince_thorium.addOrReplaceChild("cristal_paume_1_r1", CubeListBuilder.create().texOffs(650, 386).addBox(-2.0F, -5.0F, -2.0F, 4.0F, 10.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.0F, -1.0F, -4.0F, 0.0F, 0.0F, 0.2618F));

		PartDefinition pouce_r1 = pince_thorium.addOrReplaceChild("pouce_r1", CubeListBuilder.create().texOffs(0, 317).addBox(-4.0F, -9.0F, -4.0F, 8.0F, 18.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(12.0F, 13.0F, 0.0F, 0.0F, 0.0F, 0.4363F));

		PartDefinition doigt_haut = pince_thorium.addOrReplaceChild("doigt_haut", CubeListBuilder.create().texOffs(448, 212).addBox(-6.0F, -2.0F, -9.0F, 12.0F, 26.0F, 10.0F, new CubeDeformation(0.0F))
		.texOffs(60, 367).addBox(-4.0F, 20.0F, -8.0F, 8.0F, 10.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(93, 367).addBox(-5.0F, 6.0F, -10.0F, 10.0F, 8.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 14.0F, -8.0F));

		PartDefinition doigt_bas = pince_thorium.addOrReplaceChild("doigt_bas", CubeListBuilder.create().texOffs(493, 212).addBox(-6.0F, -2.0F, -1.0F, 12.0F, 26.0F, 10.0F, new CubeDeformation(0.0F))
		.texOffs(134, 367).addBox(-4.0F, 20.0F, 0.0F, 8.0F, 10.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(167, 367).addBox(-5.0F, 6.0F, 0.0F, 10.0F, 8.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 14.0F, 8.0F));

		PartDefinition loc_impact = pince_thorium.addOrReplaceChild("loc_impact", CubeListBuilder.create(), PartPose.offset(0.0F, 44.0F, 0.0F));

		PartDefinition queue_1 = bassin.addOrReplaceChild("queue_1", CubeListBuilder.create().texOffs(606, 286).addBox(-9.0F, -9.0F, 0.0F, 18.0F, 18.0F, 12.0F, new CubeDeformation(0.0F))
		.texOffs(155, 344).addBox(-11.0F, -10.0F, 8.0F, 22.0F, 20.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(944, 433).addBox(-8.0F, -10.0F, 2.0F, 7.0F, 2.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(969, 433).addBox(1.0F, -10.0F, 2.0F, 7.0F, 2.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(210, 386).addBox(-11.0F, -4.0F, 2.0F, 2.0F, 8.0F, 7.0F, new CubeDeformation(0.0F))
		.texOffs(229, 386).addBox(9.0F, -4.0F, 2.0F, 2.0F, 8.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 6.0F, 14.0F, -0.6109F, 0.0F, 0.0F));

		PartDefinition queue_pique_1_r1 = queue_1.addOrReplaceChild("queue_pique_1_r1", CubeListBuilder.create().texOffs(915, 402).addBox(-2.0F, -3.0F, -2.0F, 4.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -12.0F, 5.0F, 0.2618F, 0.0F, 0.0F));

		PartDefinition queue_2 = queue_1.addOrReplaceChild("queue_2", CubeListBuilder.create().texOffs(819, 286).addBox(-8.0F, -8.0F, 0.0F, 16.0F, 16.0F, 12.0F, new CubeDeformation(0.0F))
		.texOffs(599, 344).addBox(-10.0F, -9.0F, 8.0F, 20.0F, 18.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(994, 433).addBox(-7.0F, -9.0F, 2.0F, 6.0F, 2.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(0, 442).addBox(1.0F, -9.0F, 2.0F, 6.0F, 2.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(248, 386).addBox(-10.0F, -4.0F, 2.0F, 2.0F, 8.0F, 7.0F, new CubeDeformation(0.0F))
		.texOffs(267, 386).addBox(8.0F, -4.0F, 2.0F, 2.0F, 8.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 11.0F, -0.2618F, 0.0F, 0.0F));

		PartDefinition queue_pique_2_r1 = queue_2.addOrReplaceChild("queue_pique_2_r1", CubeListBuilder.create().texOffs(932, 402).addBox(-2.0F, -3.0F, -2.0F, 4.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -11.0F, 5.0F, 0.2618F, 0.0F, 0.0F));

		PartDefinition queue_3 = queue_2.addOrReplaceChild("queue_3", CubeListBuilder.create().texOffs(83, 317).addBox(-7.0F, -7.0F, 0.0F, 14.0F, 14.0F, 12.0F, new CubeDeformation(0.0F))
		.texOffs(208, 367).addBox(-9.0F, -8.0F, 8.0F, 18.0F, 16.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(23, 442).addBox(-6.0F, -8.0F, 2.0F, 5.0F, 2.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(44, 442).addBox(1.0F, -8.0F, 2.0F, 5.0F, 2.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(286, 386).addBox(-9.0F, -4.0F, 2.0F, 2.0F, 8.0F, 7.0F, new CubeDeformation(0.0F))
		.texOffs(305, 386).addBox(7.0F, -4.0F, 2.0F, 2.0F, 8.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 11.0F));

		PartDefinition queue_pique_3_r1 = queue_3.addOrReplaceChild("queue_pique_3_r1", CubeListBuilder.create().texOffs(949, 402).addBox(-2.0F, -3.0F, -2.0F, 4.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -10.0F, 5.0F, 0.2618F, 0.0F, 0.0F));

		PartDefinition queue_4 = queue_3.addOrReplaceChild("queue_4", CubeListBuilder.create().texOffs(509, 317).addBox(-6.0F, -6.0F, 0.0F, 12.0F, 12.0F, 12.0F, new CubeDeformation(0.0F))
		.texOffs(652, 367).addBox(-8.0F, -7.0F, 8.0F, 16.0F, 14.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(65, 442).addBox(-5.0F, -7.0F, 2.0F, 4.0F, 2.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(84, 442).addBox(1.0F, -7.0F, 2.0F, 4.0F, 2.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(324, 386).addBox(-8.0F, -4.0F, 2.0F, 2.0F, 8.0F, 7.0F, new CubeDeformation(0.0F))
		.texOffs(343, 386).addBox(6.0F, -4.0F, 2.0F, 2.0F, 8.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 11.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition queue_pique_4_r1 = queue_4.addOrReplaceChild("queue_pique_4_r1", CubeListBuilder.create().texOffs(966, 402).addBox(-2.0F, -3.0F, -2.0F, 4.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -9.0F, 5.0F, 0.2618F, 0.0F, 0.0F));

		PartDefinition queue_5 = queue_4.addOrReplaceChild("queue_5", CubeListBuilder.create().texOffs(204, 344).addBox(-5.0F, -5.0F, 0.0F, 10.0F, 10.0F, 12.0F, new CubeDeformation(0.0F))
		.texOffs(667, 386).addBox(-7.0F, -6.0F, 8.0F, 14.0F, 12.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(103, 442).addBox(-4.0F, -6.0F, 2.0F, 3.0F, 2.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(120, 442).addBox(1.0F, -6.0F, 2.0F, 3.0F, 2.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(362, 386).addBox(-7.0F, -4.0F, 2.0F, 2.0F, 8.0F, 7.0F, new CubeDeformation(0.0F))
		.texOffs(381, 386).addBox(5.0F, -4.0F, 2.0F, 2.0F, 8.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 11.0F, 0.2618F, 0.0F, 0.0F));

		PartDefinition queue_pique_5_r1 = queue_5.addOrReplaceChild("queue_pique_5_r1", CubeListBuilder.create().texOffs(983, 402).addBox(-2.0F, -3.0F, -2.0F, 4.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -8.0F, 5.0F, 0.2618F, 0.0F, 0.0F));

		PartDefinition queue_6 = queue_5.addOrReplaceChild("queue_6", CubeListBuilder.create().texOffs(644, 344).addBox(-4.0F, -4.0F, 0.0F, 8.0F, 8.0F, 12.0F, new CubeDeformation(0.0F))
		.texOffs(945, 386).addBox(-6.0F, -5.0F, 8.0F, 12.0F, 10.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 11.0F, 0.3491F, 0.0F, 0.0F));

		PartDefinition queue_pointe = queue_6.addOrReplaceChild("queue_pointe", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 11.0F));

		PartDefinition pointe_cristal_4_r1 = queue_pointe.addOrReplaceChild("pointe_cristal_4_r1", CubeListBuilder.create().texOffs(736, 386).addBox(-1.5F, -5.0F, -2.0F, 3.0F, 10.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.5F, -5.0F, -1.0F, 0.3491F, 0.0F, -0.3491F));

		PartDefinition pointe_cristal_3_r1 = queue_pointe.addOrReplaceChild("pointe_cristal_3_r1", CubeListBuilder.create().texOffs(721, 386).addBox(-1.5F, -5.0F, -2.0F, 3.0F, 10.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5F, -4.0F, -3.0F, 0.2618F, 0.0F, 0.2618F));

		PartDefinition pointe_cristal_2_r1 = queue_pointe.addOrReplaceChild("pointe_cristal_2_r1", CubeListBuilder.create().texOffs(700, 386).addBox(-2.0F, -4.0F, -3.0F, 4.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 0.0F, -1.0F, -0.3491F, 0.0F, -0.2618F));

		PartDefinition pointe_cristal_1_r1 = queue_pointe.addOrReplaceChild("pointe_cristal_1_r1", CubeListBuilder.create().texOffs(689, 367).addBox(-2.0F, -6.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -8.0F, -2.0F, 0.5236F, 0.0F, 0.0F));

		PartDefinition jambe_av_g = boss.addOrReplaceChild("jambe_av_g", CubeListBuilder.create().texOffs(776, 0).addBox(-15.0F, -2.0F, -13.0F, 30.0F, 24.0F, 26.0F, new CubeDeformation(0.0F))
		.texOffs(795, 317).addBox(-1.0F, 0.0F, -16.0F, 2.0F, 20.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(905, 212).addBox(-17.0F, 0.0F, -9.0F, 2.0F, 16.0F, 18.0F, new CubeDeformation(0.0F))
		.texOffs(806, 317).addBox(-2.0F, 2.0F, 13.0F, 4.0F, 20.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(-19.0F, -60.0F, -10.0F));

		PartDefinition debris_cuisse_av_g = jambe_av_g.addOrReplaceChild("debris_cuisse_av_g", CubeListBuilder.create().texOffs(225, 128).addBox(-16.0F, 2.0F, -14.0F, 32.0F, 12.0F, 28.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition genou_av_g = jambe_av_g.addOrReplaceChild("genou_av_g", CubeListBuilder.create().texOffs(540, 251).addBox(-13.0F, -2.0F, -11.0F, 26.0F, 10.0F, 22.0F, new CubeDeformation(0.0F))
		.texOffs(226, 77).addBox(-15.0F, 6.0F, -12.0F, 30.0F, 22.0F, 24.0F, new CubeDeformation(0.0F))
		.texOffs(871, 171).addBox(-16.0F, 14.0F, -13.0F, 32.0F, 12.0F, 26.0F, new CubeDeformation(0.0F))
		.texOffs(418, 344).addBox(-1.0F, 8.0F, -15.0F, 2.0F, 18.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(78, 386).addBox(-5.0F, -2.0F, -17.0F, 10.0F, 9.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(699, 402).addBox(-2.0F, -1.0F, -21.0F, 4.0F, 5.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(568, 367).addBox(-18.0F, 16.0F, -3.0F, 4.0F, 10.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 22.0F, 0.0F));

		PartDefinition pied_av_g = genou_av_g.addOrReplaceChild("pied_av_g", CubeListBuilder.create().texOffs(346, 128).addBox(-17.0F, -1.0F, -18.0F, 34.0F, 11.0F, 29.0F, new CubeDeformation(0.0F))
		.texOffs(135, 402).addBox(10.0F, 3.0F, -22.0F, 7.0F, 7.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(158, 402).addBox(-3.0F, 3.0F, -22.0F, 6.0F, 7.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(179, 402).addBox(-17.0F, 3.0F, -22.0F, 7.0F, 7.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(718, 402).addBox(-7.0F, 1.0F, 11.0F, 14.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 28.0F, 0.0F));

		PartDefinition jambe_av_d = boss.addOrReplaceChild("jambe_av_d", CubeListBuilder.create().texOffs(889, 0).addBox(-15.0F, -2.0F, -13.0F, 30.0F, 24.0F, 26.0F, new CubeDeformation(0.0F))
		.texOffs(821, 317).addBox(-5.0F, 0.0F, -16.0F, 10.0F, 20.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(946, 212).addBox(15.0F, 0.0F, -9.0F, 2.0F, 16.0F, 18.0F, new CubeDeformation(0.0F))
		.texOffs(848, 317).addBox(-2.0F, 2.0F, 13.0F, 4.0F, 20.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(19.0F, -60.0F, -10.0F));

		PartDefinition debris_cuisse_av_d = jambe_av_d.addOrReplaceChild("debris_cuisse_av_d", CubeListBuilder.create().texOffs(473, 128).addBox(-16.0F, 2.0F, -14.0F, 32.0F, 12.0F, 28.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition genou_av_d = jambe_av_d.addOrReplaceChild("genou_av_d", CubeListBuilder.create().texOffs(637, 251).addBox(-13.0F, -2.0F, -11.0F, 26.0F, 10.0F, 22.0F, new CubeDeformation(0.0F))
		.texOffs(335, 77).addBox(-15.0F, 6.0F, -12.0F, 30.0F, 22.0F, 24.0F, new CubeDeformation(0.0F))
		.texOffs(0, 212).addBox(-16.0F, 14.0F, -13.0F, 32.0F, 12.0F, 26.0F, new CubeDeformation(0.0F))
		.texOffs(429, 344).addBox(-1.0F, 8.0F, -15.0F, 2.0F, 18.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(111, 386).addBox(-5.0F, -2.0F, -17.0F, 10.0F, 9.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(753, 402).addBox(-2.0F, -1.0F, -21.0F, 4.0F, 5.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(589, 367).addBox(14.0F, 16.0F, -3.0F, 4.0F, 10.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 22.0F, 0.0F));

		PartDefinition pied_av_d = genou_av_d.addOrReplaceChild("pied_av_d", CubeListBuilder.create().texOffs(594, 128).addBox(-17.0F, -1.0F, -18.0F, 34.0F, 11.0F, 29.0F, new CubeDeformation(0.0F))
		.texOffs(202, 402).addBox(-17.0F, 3.0F, -22.0F, 7.0F, 7.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(225, 402).addBox(-3.0F, 3.0F, -22.0F, 6.0F, 7.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(246, 402).addBox(10.0F, 3.0F, -22.0F, 7.0F, 7.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(772, 402).addBox(-7.0F, 1.0F, 11.0F, 14.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 28.0F, 0.0F));

		PartDefinition jambe_ar_g = boss.addOrReplaceChild("jambe_ar_g", CubeListBuilder.create().texOffs(0, 77).addBox(-15.0F, -2.0F, -13.0F, 30.0F, 24.0F, 26.0F, new CubeDeformation(0.0F))
		.texOffs(863, 317).addBox(-1.0F, 0.0F, -16.0F, 2.0F, 20.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(0, 251).addBox(-17.0F, 0.0F, -9.0F, 2.0F, 16.0F, 18.0F, new CubeDeformation(0.0F))
		.texOffs(874, 317).addBox(-2.0F, 2.0F, 13.0F, 4.0F, 20.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(-24.0F, -60.0F, 18.0F));

		PartDefinition debris_cuisse_ar_g = jambe_ar_g.addOrReplaceChild("debris_cuisse_ar_g", CubeListBuilder.create().texOffs(721, 128).addBox(-16.0F, 2.0F, -14.0F, 32.0F, 12.0F, 28.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition genou_ar_g = jambe_ar_g.addOrReplaceChild("genou_ar_g", CubeListBuilder.create().texOffs(734, 251).addBox(-13.0F, -2.0F, -11.0F, 26.0F, 10.0F, 22.0F, new CubeDeformation(0.0F))
		.texOffs(444, 77).addBox(-15.0F, 6.0F, -12.0F, 30.0F, 22.0F, 24.0F, new CubeDeformation(0.0F))
		.texOffs(117, 212).addBox(-16.0F, 14.0F, -13.0F, 32.0F, 12.0F, 26.0F, new CubeDeformation(0.0F))
		.texOffs(440, 344).addBox(-1.0F, 8.0F, -15.0F, 2.0F, 18.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(144, 386).addBox(-5.0F, -2.0F, -17.0F, 10.0F, 9.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(807, 402).addBox(-2.0F, -1.0F, -21.0F, 4.0F, 5.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(610, 367).addBox(-18.0F, 16.0F, -3.0F, 4.0F, 10.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 22.0F, 0.0F));

		PartDefinition pied_ar_g = genou_ar_g.addOrReplaceChild("pied_ar_g", CubeListBuilder.create().texOffs(842, 128).addBox(-17.0F, -1.0F, -18.0F, 34.0F, 11.0F, 29.0F, new CubeDeformation(0.0F))
		.texOffs(269, 402).addBox(10.0F, 3.0F, -22.0F, 7.0F, 7.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(292, 402).addBox(-3.0F, 3.0F, -22.0F, 6.0F, 7.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(313, 402).addBox(-17.0F, 3.0F, -22.0F, 7.0F, 7.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(826, 402).addBox(-7.0F, 1.0F, 11.0F, 14.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 28.0F, 0.0F));

		PartDefinition jambe_ar_d = boss.addOrReplaceChild("jambe_ar_d", CubeListBuilder.create().texOffs(113, 77).addBox(-15.0F, -2.0F, -13.0F, 30.0F, 24.0F, 26.0F, new CubeDeformation(0.0F))
		.texOffs(889, 317).addBox(-5.0F, 0.0F, -16.0F, 10.0F, 20.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(41, 251).addBox(15.0F, 0.0F, -9.0F, 2.0F, 16.0F, 18.0F, new CubeDeformation(0.0F))
		.texOffs(916, 317).addBox(-2.0F, 2.0F, 13.0F, 4.0F, 20.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(24.0F, -60.0F, 18.0F));

		PartDefinition debris_cuisse_ar_d = jambe_ar_d.addOrReplaceChild("debris_cuisse_ar_d", CubeListBuilder.create().texOffs(0, 171).addBox(-16.0F, 2.0F, -14.0F, 32.0F, 12.0F, 28.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition genou_ar_d = jambe_ar_d.addOrReplaceChild("genou_ar_d", CubeListBuilder.create().texOffs(831, 251).addBox(-13.0F, -2.0F, -11.0F, 26.0F, 10.0F, 22.0F, new CubeDeformation(0.0F))
		.texOffs(553, 77).addBox(-15.0F, 6.0F, -12.0F, 30.0F, 22.0F, 24.0F, new CubeDeformation(0.0F))
		.texOffs(234, 212).addBox(-16.0F, 14.0F, -13.0F, 32.0F, 12.0F, 26.0F, new CubeDeformation(0.0F))
		.texOffs(451, 344).addBox(-1.0F, 8.0F, -15.0F, 2.0F, 18.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(177, 386).addBox(-5.0F, -2.0F, -17.0F, 10.0F, 9.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(861, 402).addBox(-2.0F, -1.0F, -21.0F, 4.0F, 5.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(631, 367).addBox(14.0F, 16.0F, -3.0F, 4.0F, 10.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 22.0F, 0.0F));

		PartDefinition pied_ar_d = genou_ar_d.addOrReplaceChild("pied_ar_d", CubeListBuilder.create().texOffs(121, 171).addBox(-17.0F, -1.0F, -18.0F, 34.0F, 11.0F, 29.0F, new CubeDeformation(0.0F))
		.texOffs(336, 402).addBox(-17.0F, 3.0F, -22.0F, 7.0F, 7.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(359, 402).addBox(-3.0F, 3.0F, -22.0F, 6.0F, 7.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(380, 402).addBox(10.0F, 3.0F, -22.0F, 7.0F, 7.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(880, 402).addBox(-7.0F, 1.0F, 11.0F, 14.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 28.0F, 0.0F));

		PartDefinition epave = boss.addOrReplaceChild("epave", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition epave_14_r1 = epave.addOrReplaceChild("epave_14_r1", CubeListBuilder.create().texOffs(403, 402).addBox(-2.0F, -3.5F, -2.0F, 4.0F, 7.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(18.0F, -3.5F, 12.0F, -0.1745F, 0.0F, -0.3491F));

		PartDefinition epave_13_r1 = epave.addOrReplaceChild("epave_13_r1", CubeListBuilder.create().texOffs(31, 414).addBox(-2.0F, -2.5F, -2.0F, 4.0F, 5.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-20.0F, -2.5F, -10.0F, 0.0F, 0.0F, 0.4363F));

		PartDefinition epave_12_r1 = epave.addOrReplaceChild("epave_12_r1", CubeListBuilder.create().texOffs(974, 386).addBox(-3.0F, -3.0F, -3.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, -3.0F, 21.0F, 0.1745F, 0.0F, -0.1745F));

		PartDefinition epave_11_r1 = epave.addOrReplaceChild("epave_11_r1", CubeListBuilder.create().texOffs(770, 386).addBox(-3.0F, -4.0F, -3.0F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.0F, -4.0F, 9.0F, -0.1745F, 0.0F, 0.2618F));

		PartDefinition epave_10_r1 = epave.addOrReplaceChild("epave_10_r1", CubeListBuilder.create().texOffs(888, 386).addBox(-2.0F, -4.5F, -2.0F, 4.0F, 9.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.0F, -4.5F, -6.0F, 0.0F, 0.0F, -0.3491F));

		PartDefinition epave_9_r1 = epave.addOrReplaceChild("epave_9_r1", CubeListBuilder.create().texOffs(751, 386).addBox(-2.5F, -5.0F, -2.0F, 5.0F, 10.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.5F, -5.0F, -4.0F, 0.0F, 0.0F, 0.3491F));

		PartDefinition epave_8_r1 = epave.addOrReplaceChild("epave_8_r1", CubeListBuilder.create().texOffs(847, 386).addBox(-6.0F, -2.5F, -4.0F, 12.0F, 5.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.0F, -2.5F, 26.0F, 0.0F, 0.4363F, 0.0F));

		PartDefinition epave_7_r1 = epave.addOrReplaceChild("epave_7_r1", CubeListBuilder.create().texOffs(400, 386).addBox(-6.0F, -2.5F, -5.0F, 12.0F, 5.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -2.5F, -7.0F, 0.0F, -0.5236F, 0.0F));

		PartDefinition epave_6_r1 = epave.addOrReplaceChild("epave_6_r1", CubeListBuilder.create().texOffs(306, 344).addBox(-7.0F, -3.0F, -8.0F, 14.0F, 6.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-19.0F, -3.0F, 14.0F, 0.0F, 0.2618F, 0.0F));

		PartDefinition epave_5_r1 = epave.addOrReplaceChild("epave_5_r1", CubeListBuilder.create().texOffs(876, 286).addBox(-9.0F, -6.0F, -8.0F, 18.0F, 12.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0F, -6.0F, 12.0F, 0.0F, -0.1745F, 0.0F));

		PartDefinition epave_4_r1 = epave.addOrReplaceChild("epave_4_r1", CubeListBuilder.create().texOffs(249, 344).addBox(-7.0F, -4.0F, -7.0F, 14.0F, 8.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(21.0F, -4.0F, 7.0F, 0.0F, 0.3491F, 0.0F));

		PartDefinition epave_3_r1 = epave.addOrReplaceChild("epave_3_r1", CubeListBuilder.create().texOffs(462, 344).addBox(-8.0F, -3.5F, -7.0F, 16.0F, 7.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-18.0F, -3.5F, -11.0F, 0.0F, -0.4363F, 0.0F));

		PartDefinition epave_2_r1 = epave.addOrReplaceChild("epave_2_r1", CubeListBuilder.create().texOffs(931, 317).addBox(-8.0F, -4.5F, -7.0F, 16.0F, 9.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -4.5F, -17.0F, 0.0F, 0.1745F, 0.0F));

		PartDefinition epave_1_r1 = epave.addOrReplaceChild("epave_1_r1", CubeListBuilder.create().texOffs(685, 344).addBox(-7.0F, -3.0F, -7.0F, 14.0F, 6.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(17.0F, -3.0F, -13.0F, 0.0F, -0.2618F, 0.0F));

		return LayerDefinition.create(meshdefinition, 1024, 512);
	}

	@Override
	public void setupAnim(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {

	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		boss.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}