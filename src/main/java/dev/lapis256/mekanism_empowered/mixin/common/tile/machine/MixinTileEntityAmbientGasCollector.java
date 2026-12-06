package dev.lapis256.mekanism_empowered.mixin.common.tile.machine;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import dev.lapis256.mekanism_empowered.mixin_impl.MixinImplTileEntityElectricPump;
import mekanism.common.tile.base.TileEntityMekanism;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;


@Pseudo
@Mixin(targets = "com.jerry.mekmm.common.tile.machine.TileEntityAmbientGasCollector", remap = false)
public class MixinTileEntityAmbientGasCollector extends TileEntityMekanism {
    public MixinTileEntityAmbientGasCollector(Holder<Block> blockProvider, BlockPos pos, BlockState state) {
        super(blockProvider, pos, state);
    }

    @Definition(id = "upgradeComponent", field = "Lcom/jerry/mekmm/common/tile/machine/TileEntityAmbientGasCollector;upgradeComponent:Lmekanism/common/tile/component/TileComponentUpgrade;")
    @Definition(id = "getUpgrades", method = "Lmekanism/common/tile/component/TileComponentUpgrade;getUpgrades(Lmekanism/api/Upgrade;)I")
    @Definition(id = "SPEED", field = "Lmekanism/api/Upgrade;SPEED:Lmekanism/api/Upgrade;")
    @Expression("? * (1 + this.upgradeComponent.getUpgrades(SPEED))")
    @ModifyExpressionValue(method = "recalculateUpgrades", at = @At("MIXINEXTRAS:EXPRESSION"))
    private int mekanismEmpowered$modifyOutputRate(int original) {
        return MixinImplTileEntityElectricPump.modifyOutputRate(this, original);
    }

    @ModifyReturnValue(method = "estimateIncrementAmount", at = @At("RETURN"))
    private int mekanismEmpowered$modifyCollectAmount(int original) {
        return MixinImplTileEntityElectricPump.modifyWaterOutputAmount(this, original);
    }
}
