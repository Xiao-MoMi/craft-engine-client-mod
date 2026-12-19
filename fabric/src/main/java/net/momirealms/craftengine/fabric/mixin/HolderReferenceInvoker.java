package net.momirealms.craftengine.fabric.mixin;

import it.unimi.dsi.fastutil.objects.ReferenceSet;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.core.Holder;
import net.minecraft.tags.TagKey;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Environment(EnvType.CLIENT)
@Mixin(Holder.Reference.class)
public interface HolderReferenceInvoker<T> {

    @Invoker("bindValue")
    void ce$callBindValue(T object);

    @Accessor("tags")
    ReferenceSet<TagKey<T>> ce$tags();

    @Accessor("tags")
    void ce$tags(ReferenceSet<TagKey<T>> tags);
}
