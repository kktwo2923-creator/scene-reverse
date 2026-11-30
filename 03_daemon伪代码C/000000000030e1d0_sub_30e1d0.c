// sub_30e1d0 at 0x30e1d0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_30e1d0(int64_t x0)
{
    x1 = 0x7000000;
    if (x0 <= x1) {
        if (x0 == 0) {
            x0 = xzr;
            return x0;
        } else {
label_30e1e8:
            x1 = *(void*)(x28 + 0x30);
            x2 = *(void*)(x1 + 0x668);
            x3 = 0x5f89e29b87429bd1;
            x2 -= x3;
            x3 = -0x18fc812e5f4bd725;
            x3 ^= x2;
            __asm("umulh x4, x2, x3");
            x3 = x2 * x3;
            x3 ^= x4;
            __asm("ubfx x3, x3, #0x6, #0x1a");
            x3 += 1;
            __asm("scvtf d0, x3");
            __asm("fmov x3, d0");
            __asm("ubfx x4, x3, #0x34, #0xb");
            x4 -= 0x3ff;
            __asm("ubfx x5, x3, #0x2f, #0x5");
            __asm("ubfx x6, x3, #0x1b, #0x14");
            __asm("lsr x3, x3, #0x2c");
            x3 &= 0xf8;
            x5 += 1;
            __asm("scvtf d0, x4");
            __asm("ucvtf d1, x6");
            *(void*)(x1 + 0x668) = x2;
            x1 += 0x660;
            0 = *(void*)(x1 + x3);
            0 = *(void*)(x1 + (x5 << 3));
            __asm("fadd d0, d2, d0");
            __asm("fsub d2, d3, d2");
            __asm("fmul d1, d1, d2");
            0 = *(uint64_t*)0xf14b0;
            __asm("fmadd d0, d1, d2, d0");
            __asm("fmov d1, #26.0");
            __asm("fsub d0, d0, d1");
            __asm("fcmp d0, #0.0");
            if (0 > 0) {
                __asm("fmov d0, xzr");
            }
            __asm("scvtf d1, x0");
            0 = *(uint64_t*)0xf14d8;
            __asm("fmul d1, d1, d2");
            __asm("fmul d0, d0, d1");
            __asm("fcvtzs w1, d0");
            x0 = x1 + 1;
            return x0;
        }
    } else {
        x0 = 0x7000000;
        goto label_30e1e8;
    }
}

