// sub_36ce40 at 0x36ce40, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_36ce40()
{
    x0 = *(uint64_t*)0x697346;
    if (x0 != 0) {
        __asm("mrs x0, tpidr_el0");
        x27 = *(uint64_t*)0x697560;
        *(void*)(x0 + x27) = x28;
    }
    return x0;
}

