package dev.lapis256.mekanism_empowered.mixin.common.tile.machine;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import dev.lapis256.mekanism_empowered.mixin_impl.MixinImplTileEntityElectricPump;
import mekanism.api.chemical.ChemicalStack;
import mekanism.common.tile.base.TileEntityMekanism;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;


@Pseudo
@Mixin(targets = "fixdol.mekanismelements.common.tile.machine.TileEntityAirCompressor", remap = false)
public class MixinTileEntityAirCompressor extends TileEntityMekanism {
    public MixinTileEntityAirCompressor(Holder<Block> blockProvider, BlockPos pos, BlockState state) {
        super(blockProvider, pos, state);
    }

    @ModifyExpressionValue(method = "onUpdateServer", at = @At(value = "INVOKE", target = "Lmekanism/api/chemical/ChemicalStack;getAmount()J"))
    private long mekanismEmpowered$modifyNeededSpace(long original) {
        return MixinImplTileEntityElectricPump.modifyWaterOutputAmount(this, (int) original);
    }

    @ModifyArg(method = "onUpdateServer", at = @At(value = "INVOKE", target = "Lmekanism/api/chemical/IChemicalTank;insert(Lmekanism/api/chemical/ChemicalStack;Lmekanism/api/Action;Lmekanism/api/AutomationType;)Lmekanism/api/chemical/ChemicalStack;"), index = 0)
    private ChemicalStack mekanismEmpowered$modifyOutputAmount(ChemicalStack stack) {
        int amount = MixinImplTileEntityElectricPump.modifyWaterOutputAmount(this, (int) stack.getAmount());
        return stack.copyWithAmount(amount);
    }

    @ModifyArg(method = "onUpdateServer", at = @At(value = "INVOKE", target = "Lmekanism/common/util/ChemicalUtil;emit(Ljava/util/Collection;Lmekanism/api/chemical/IChemicalTank;J)V"), index = 2)
    private long mekanismEmpowered$modifyOutputRate(long original) {
        return MixinImplTileEntityElectricPump.modifyOutputRate(this, (int) original);
    }
}
