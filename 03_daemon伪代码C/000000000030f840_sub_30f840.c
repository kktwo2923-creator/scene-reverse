// sub_30f840 at 0x30f840, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
void sub_30f840(int64_t x0, int64_t x1)
{
    x2 = *(void*)(x0 + 0x40);
    x27 = *(void*)(x2);
    __asm("ubfx x1, x1, #0x0, #0x10");
    x1 = *(void*)(x2 + x1);
    __asm("mvn x1, x1");
    *(void*)(x0 + 0x38) = x1;
    return;
}

