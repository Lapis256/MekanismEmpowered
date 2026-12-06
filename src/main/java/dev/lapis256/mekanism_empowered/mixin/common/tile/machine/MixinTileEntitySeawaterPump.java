package dev.lapis256.mekanism_empowered.mixin.common.tile.machine;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import dev.lapis256.mekanism_empowered.mixin_impl.MixinImplTileEntityElectricPump;
import mekanism.common.tile.base.TileEntityMekanism;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.fluids.FluidStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;


@Pseudo
@Mixin(targets = "fixdol.mekanismelements.common.tile.machine.TileEntitySeawaterPump", remap = false)
public class MixinTileEntitySeawaterPump extends TileEntityMekanism {
    public MixinTileEntitySeawaterPump(Holder<Block> blockProvider, BlockPos pos, BlockState state) {
        super(blockProvider, pos, state);
    }

    @ModifyExpressionValue(method = "onUpdateServer", at = @At(value = "INVOKE", target = "Lnet/neoforged/neoforge/fluids/FluidStack;getAmount()I"))
    private int mekanismEmpowered$modifyNeededSpace(int original) {
        return MixinImplTileEntityElectricPump.modifyWaterOutputAmount(this, original);
    }

    @ModifyArg(method = "onUpdateServer", at = @At(value = "INVOKE", target = "Lmekanism/common/capabilities/fluid/BasicFluidTank;insert(Lnet/neoforged/neoforge/fluids/FluidStack;Lmekanism/api/Action;Lmekanism/api/AutomationType;)Lnet/neoforged/neoforge/fluids/FluidStack;"), index = 0)
    private FluidStack mekanismEmpowered$modifyOutputAmount(FluidStack stack) {
        int amount = MixinImplTileEntityElectricPump.modifyWaterOutputAmount(this, stack.getAmount());
        return stack.copyWithAmount(amount);
    }

    @ModifyArg(method = "onUpdateServer", at = @At(value = "INVOKE", target = "Lmekanism/common/util/FluidUtils;emit(Ljava/util/Collection;Lmekanism/api/fluid/IExtendedFluidTank;I)V"), index = 2)
    private int mekanismEmpowered$modifyOutputRate(int original) {
        return MixinImplTileEntityElectricPump.modifyOutputRate(this, original);
    }
}
