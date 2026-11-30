// sub_36ce20 at 0x36ce20, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_36ce20()
{
    x0 = *(uint64_t*)0x697346;
    if (x0 != 0) {
        __asm("mrs x0, tpidr_el0");
        x27 = *(uint64_t*)0x697560;
        x28 = *(void*)(x0 + x27);
    }
    return x0;
}

