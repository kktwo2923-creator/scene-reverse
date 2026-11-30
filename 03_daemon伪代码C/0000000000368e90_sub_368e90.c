// sub_368e90 at 0x368e90, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_368e90(int64_t x6)
{
    x28 = x6;
    sub_36ce40();
    x0 = *(void*)(x5);
    x29 = *(void*)(x5 + 0x28);
    x30 = *(void*)(x5 + 0x20);
    x26 = *(void*)(x5 + 0x18);
    *(void*)(x5) = xzr;
    *(void*)(x5 + 0x28) = xzr;
    *(void*)(x5 + 0x20) = xzr;
    *(void*)(x5 + 0x18) = xzr;
    x6 = *(void*)(x5 + 8);
    goto *x6; /* computed jump */
}

