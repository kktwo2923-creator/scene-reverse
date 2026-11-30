// sub_30f560 at 0x30f560, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_30f560(int64_t x0)
{
    x3 = *(void*)(x0 + 0x20);
    if (x3 != 1) {
        __asm("lsl x4, x3, #0xd");
        x5 = *(void*)(x0 + 0x68);
        x6 = *(void*)(x0 + 0x18);
        __asm("ubfiz x2, x3, #0x4, #0x33");
        x3 = x6 + (x3 << 13);
        x3 -= ((uint64_t)x4 >> 6);
        x4 = x3 - 0x80;
        x5 -= 16;
        __asm("csel x0, x4, x3, ls");
        x1 = x2;
        return x0;
    } else {
        x3 = *(void*)(x0 + 0x68);
        x4 = *(void*)(x0 + 0x18);
        x5 = 0x1f80;
        x5 += x4;
        x6 = 0x1f00;
        x4 = x6 + x4;
        x3 -= 16;
        __asm("csel x0, x4, x5, ls");
        x1 = 16;
        x2 = x1;
        return x0;
    }
}

