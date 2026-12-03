package dev.lapis256.mekanism_empowered.mixin.common.tile.machine;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.lapis256.mekanism_empowered.mixin_impl.MixinImplTileEntityElectricPump;
import mekanism.api.Action;
import mekanism.api.AutomationType;
import mekanism.api.chemical.ChemicalStack;
import mekanism.api.chemical.IChemicalTank;
import mekanism.common.tile.base.TileEntityMekanism;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;


@Pseudo
@Mixin(targets = "fixdol.mekanismelements.common.tile.machine.TileEntityAirCompressor", remap = false)
public class MixinTileEntityAirCompressor extends TileEntityMekanism {
    public MixinTileEntityAirCompressor(Holder<Block> blockProvider, BlockPos pos, BlockState state) {
        super(blockProvider, pos, state);
    }

    @WrapOperation(method = "onUpdateServer", at = @At(value = "INVOKE", target = "Lmekanism/api/chemical/ChemicalStack;getAmount()J"))
    private long mekanismEmpowered$modifyNeededSpace(ChemicalStack stack, Operation<Long> original) {
        return MixinImplTileEntityElectricPump.modifyWaterOutputAmount(this, original.call(stack).intValue());
    }

    @WrapOperation(method = "onUpdateServer", at = @At(value = "INVOKE", target = "Lmekanism/api/chemical/IChemicalTank;insert(Lmekanism/api/chemical/ChemicalStack;Lmekanism/api/Action;Lmekanism/api/AutomationType;)Lmekanism/api/chemical/ChemicalStack;"))
    private ChemicalStack mekanismEmpowered$modifyOutputAmount(IChemicalTank tank, ChemicalStack stack, Action action, AutomationType automationType, Operation<ChemicalStack> original) {
        int amount = MixinImplTileEntityElectricPump.modifyWaterOutputAmount(this, (int) stack.getAmount());
        return original.call(tank, stack.copyWithAmount(amount), action, automationType);
    }

    @Definition(id = "upgradeComponent", field = "Lfixdol/mekanismelements/common/tile/machine/TileEntityAirCompressor;upgradeComponent:Lmekanism/common/tile/component/TileComponentUpgrade;")
    @Definition(id = "getUpgrades", method = "Lmekanism/common/tile/component/TileComponentUpgrade;getUpgrades(Lmekanism/api/Upgrade;)I")
    @Definition(id = "SPEED", field = "Lmekanism/api/Upgrade;SPEED:Lmekanism/api/Upgrade;")
    @Expression("? * (1 + this.upgradeComponent.getUpgrades(SPEED))")
    @ModifyExpressionValue(method = "onUpdateServer", at = @At("MIXINEXTRAS:EXPRESSION"))
    private long mekanismEmpowered$modifyOutputRate(long original) {
        return MixinImplTileEntityElectricPump.modifyOutputRate(this, Math.toIntExact(original));
    }
}
