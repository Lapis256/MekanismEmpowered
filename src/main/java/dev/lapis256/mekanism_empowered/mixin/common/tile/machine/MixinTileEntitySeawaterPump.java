package dev.lapis256.mekanism_empowered.mixin.common.tile.machine;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.lapis256.mekanism_empowered.mixin_impl.MixinImplTileEntityElectricPump;
import mekanism.api.Action;
import mekanism.api.AutomationType;
import mekanism.common.capabilities.fluid.BasicFluidTank;
import mekanism.common.tile.base.TileEntityMekanism;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.fluids.FluidStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;


@Pseudo
@Mixin(targets = "fixdol.mekanismelements.common.tile.machine.TileEntitySeawaterPump", remap = false)
public class MixinTileEntitySeawaterPump extends TileEntityMekanism {
    public MixinTileEntitySeawaterPump(Holder<Block> blockProvider, BlockPos pos, BlockState state) {
        super(blockProvider, pos, state);
    }

    @WrapOperation(method = "onUpdateServer", at = @At(value = "INVOKE", target = "Lnet/neoforged/neoforge/fluids/FluidStack;getAmount()I"))
    private int mekanismEmpowered$modifyNeededSpace(FluidStack stack, Operation<Integer> original) {
        return MixinImplTileEntityElectricPump.modifyWaterOutputAmount(this, original.call(stack));
    }

    @WrapOperation(method = "onUpdateServer", at = @At(value = "INVOKE", target = "Lmekanism/common/capabilities/fluid/BasicFluidTank;insert(Lnet/neoforged/neoforge/fluids/FluidStack;Lmekanism/api/Action;Lmekanism/api/AutomationType;)Lnet/neoforged/neoforge/fluids/FluidStack;"))
    private FluidStack mekanismEmpowered$modifyOutputAmount(BasicFluidTank tank, FluidStack stack, Action action, AutomationType automationType, Operation<FluidStack> original) {
        int amount = MixinImplTileEntityElectricPump.modifyWaterOutputAmount(this, stack.getAmount());
        return original.call(tank, stack.copyWithAmount(amount), action, automationType);
    }

    @Definition(id = "upgradeComponent", field = "Lfixdol/mekanismelements/common/tile/machine/TileEntitySeawaterPump;upgradeComponent:Lmekanism/common/tile/component/TileComponentUpgrade;")
    @Definition(id = "getUpgrades", method = "Lmekanism/common/tile/component/TileComponentUpgrade;getUpgrades(Lmekanism/api/Upgrade;)I")
    @Definition(id = "SPEED", field = "Lmekanism/api/Upgrade;SPEED:Lmekanism/api/Upgrade;")
    @Expression("? * (1 + this.upgradeComponent.getUpgrades(SPEED))")
    @ModifyExpressionValue(method = "onUpdateServer", at = @At("MIXINEXTRAS:EXPRESSION"))
    private long mekanismEmpowered$modifyOutputRate(long original) {
        return MixinImplTileEntityElectricPump.modifyOutputRate(this, Math.toIntExact(original));
    }
}
