// sub_334b50 at 0x334b50, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_334b50()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            stack_18[0] = x2; stack_18[1] = x3;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18[0]; x3 = stack_18[1];
            continue;
        } else {
            break;
        }
        break;
    }
    stack_40 = x30;
    stack_8 = x29;
    w2 = *(void*)(x0 + 0xe0);
    if (w2 != 0) {
        if (w2 < 0x41 /* unsigned */) {
            __asm("ubfiz x2, x2, #0x3, #0x20");
            x2 += (x2 << 1);
            x4 += 0x4a0;
            x2 = x4 + x2;
            x2 = *(void*)(x2 + 8)[0]; x4 = *(void*)(x2 + 8)[1];
        } else {
            x4 = xzr;
        }
    }
    x2 += 0x384;
    w2 = *(uint64_t*)0x697384;
    x4 = *(void*)(x28 + 0x30);
    w5 = *(void*)(x4 + 0xf4);
    if (w5 <= 1 /* unsigned */) {
        __asm("cset x6, ne");
    } else {
        x6 = 1;
    }
    w4 = *(void*)(x4 + 0x122);
    x7 = x4;
    if (w7 == 0) {
        __asm("ubfx x7, x2, #0x2, #0x1e");
        x5 = 2;
        __asm("csel x4, x5, x7, hs");
    } else {
    }
    stack_24 = w2;
    if (w4 > 0) {
        x4 = *(void*)(x0 + 0x30);
        x4 = *(void*)(x4 + 0xb8);
        __asm("cset x4, ne");
        x4 |= x6;
        w5 = *(uint64_t*)0x6e55b7;
        if (((w5 >> 0) & 1) == 0) {
            if (((w4 >> 0) & 1) == 0) {
                if (x3 != 0) {
                    x2 = &sub_334d00;
                    stack_28[0] = x2; stack_28[1] = x3;
                    sub_3576c0(x0, sp + 0x28);
                    w2 = stack_24;
                }
            } else {
                x1 = 1;
                *(uint64_t*)0x6e55b7 = w1;
            }
        }
    }
    x0 += 0x7f8;
    sub_30bda0();
    w1 = *(uint64_t*)0x6e55b0;
    if (((w1 >> 0) & 1) == 0) {
        x1 = -1;
        x2 += 0x61c;
        while (true) {
            __asm("ldaxr w3, [x2]");
            x3 += x1;
            __asm("stlxr w27, w3, [x2]");
            if (x27 == 0) break;
        }
    } else {
        x1 = -1;
        x2 += 0x61c;
        __asm("ldaddal w1, w3, [x2]");
        x3 += x1;
    }
    if (w3 != 0) {
        x0 += 0x800;
        sub_30b8d0();
        x0 += 0x800;
        sub_30b8d0();
    }
    w1 = stack_24;
    __asm("cset x0, ne");
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

