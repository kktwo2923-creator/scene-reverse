// sub_3286a0 at 0x3286a0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3286a0(int64_t x0, int64_t x1, int64_t x2)
{
    *(void*)(x0) = xzr;
    *(void*)(x0 + 8)[0] = xzr; *(void*)(x0 + 8)[1] = xzr;
    *(void*)(x0 + 0x18)[0] = x1; *(void*)(x0 + 0x18)[1] = x2;
    *(void*)(x0 + 0x60) = wzr;
    *(void*)(x0 + 0x62) = wzr;
    x1 += (x2 << 13);
    *(void*)(x0 + 0x68)[0] = xzr; *(void*)(x0 + 0x68)[1] = x1;
    *(void*)(x0 + 0x78)[0] = xzr; *(void*)(x0 + 0x78)[1] = xzr;
    *(void*)(x0 + 0x64) = wzr;
    *(void*)(x0 + 0x30) = wzr;
    *(void*)(x0 + 0x34) = wzr;
    *(void*)(x0 + 0x40) = xzr;
    *(void*)(x0 + 0x48)[0] = xzr; *(void*)(x0 + 0x48)[1] = xzr;
    x0 += 0x63;
    *(void*)(x0) = wzr;
    return x0;
}

