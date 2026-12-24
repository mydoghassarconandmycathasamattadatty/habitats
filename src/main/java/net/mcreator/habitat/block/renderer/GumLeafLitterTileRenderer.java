package net.mcreator.habitat.block.renderer;

public class GumLeafLitterTileRenderer extends GeoBlockRenderer<GumLeafLitterTileEntity> {
	public GumLeafLitterTileRenderer() {
		super(new GumLeafLitterBlockModel());
	}

	@Override
	public RenderType getRenderType(GumLeafLitterTileEntity animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
		return RenderType.entityTranslucent(getTextureLocation(animatable));
	}
}