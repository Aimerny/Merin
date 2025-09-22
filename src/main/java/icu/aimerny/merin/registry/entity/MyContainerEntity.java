package icu.aimerny.merin.registry.entity;

import icu.aimerny.merin.registry.BlockEntityRegistry;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BaseContainerBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.items.ItemStackHandler;
import org.jetbrains.annotations.NotNull;

public class MyContainerEntity extends BaseContainerBlockEntity {

    private int count = 0;

    public static final int SIZE = 27;
    private final NonNullList<ItemStack> items =  NonNullList.withSize(SIZE, ItemStack.EMPTY);
    private final ItemStackHandler itemHandler = new ItemStackHandler(items){
        @Override
        protected void onContentsChanged(int slot) {
            setChanged(); // 标记区块已更改
        }
    };

    public MyContainerEntity(BlockPos pos, BlockState blockState) {
        super(BlockEntityRegistry.MY_CONTAINER_ENTITY.get(), pos, blockState);
        // 初始化item
        for (int i=0; i<SIZE; i++) {
            items.set(i, itemHandler.getStackInSlot(i));
        }
    }

    @Override
    protected @NotNull Component getDefaultName() {
        return Component.translatable("container.chest");
    }


    // 实现 getItems() 方法
    @Override
    public @NotNull NonNullList<ItemStack> getItems() {
        // 确保 items 与 itemStackHandler 同步
        for (int i = 0; i < SIZE; i++) {
            items.set(i, itemHandler.getStackInSlot(i));
        }
        return items;
    }

    @Override
    protected void setItems(NonNullList<ItemStack> items) {
        for (int i = 0; i < Math.min(items.size(), SIZE); i++) {
            itemHandler.setStackInSlot(i, items.get(i));
            this.items.set(i, items.get(i)); // 同步 items
        }
        setChanged();
    }


    @Override
    protected @NotNull AbstractContainerMenu createMenu(int containerId, @NotNull Inventory inventory) {
        return ChestMenu.threeRows(containerId, inventory, this);
    }

    @Override
    public int getContainerSize() {
        return SIZE;
    }

    public static void tick(Level level, BlockPos pos, BlockState state, MyContainerEntity entity) {
        entity.count ++;
        if (entity.count >= 100) {
            entity.count = 0;
            if(level != null && !level.isClientSide) {
                Player player = level.getNearestPlayer(pos.getX(), pos.getY(), pos.getZ(), 5.0, true);
                if(player != null) {
                    player.sendSystemMessage(Component.translatable("chat.merin.welcome"));
                }
            }
        }
    }

    @Override
    protected void saveAdditional(@NotNull CompoundTag tag, HolderLookup.@NotNull Provider registries) {
        super.saveAdditional(tag, registries);
        ContainerHelper.saveAllItems(tag, this.items, registries);
    }

    @Override
    protected void loadAdditional(@NotNull CompoundTag tag, HolderLookup.@NotNull Provider registries) {
        super.loadAdditional(tag, registries);
        ContainerHelper.loadAllItems(tag, this.items, registries);
    }

    @Override
    public @NotNull ItemStack getItem(int slot) {
        return itemHandler.getStackInSlot(slot);
    }

    @Override
    public void setItem(int slot, @NotNull ItemStack stack) {
        itemHandler.setStackInSlot(slot, stack);
    }

}
