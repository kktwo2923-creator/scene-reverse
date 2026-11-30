// sub_31bb00 at 0x31bb00, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_31bb00()
{
    while (true) {
        x16 = *(void*)(x28 + 0x18);
        if (sp <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            sub_36d420(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        } else {
            break;
        }
        break;
    }
    stack_50 = x30;
    stack_8 = x29;
    x27 = *(void*)(x0);
    w2 = *(uint64_t*)0x6e5aa0;
    if (w2 != 0) {
        sub_36bbc0(x0, x1, *(void*)(x0 + 0x88));
        *(void*)(x25) = x2;
    }
    *(void*)(x0 + 0x88) = xzr;
    x2 += 0x604;
    w2 = *(uint64_t*)0x6e5604;
    if (w2 == 0) {
        *(void*)(x0 + 0x1b8) = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        sub_36c7b0(x0, x1);
        x0 = stack_58;
        x1 = *(void*)(x0 + 0x30);
        x1 = *(void*)(x1 + 0xd0);
        x27 = *(void*)(x1);
        x2 = 0x1238;
        x1 += x2;
        x2 = stack_8;
        stack_30 = x2;
        x3 = *(void*)(x1);
        __asm("lsr x3, x3, #0x3d");
        __asm("ubfx x3, x3, #0x0, #0x8");
        stack_24 = w3;
        if (w3 == 0) {
            x4 = x2 & 0x1fffffffffffffff;
            x4 |= 0x4000000000000000;
            *(void*)(x1) = x4;
        }
        sub_318fa0();
        sub_339430(stack_58, 2, 1);
        x0 = *(void*)(x28 + 0x30);
        x0 = *(void*)(x0 + 0xd0);
        x27 = *(void*)(x0);
        x1 = 0x1258;
        x0 += x1;
        x0 = sub_31cee0(x0, stack_60);
        stack_38 = x0;
        sub_339050(stack_58, 4, 2);
        x0 = stack_38;
        __asm("scvtf d0, x0");
        x0 += 0xa60;
        x0 = *(uint64_t*)0x6e6a60;
        x1 = stack_58;
        x2 = *(void*)(x1 + 0x1b8);
        __asm("fmov d1, x0");
        __asm("fmul d0, d1, d0");
        __asm("fcvtzs x0, d0");
        x0 += x2;
        x0 += 1;
        x0 = sub_319040(x0);
        if (((w0 >> 0) & 1) != 0) {
            w0 = *(uint64_t*)0x6e5aa0;
            if (w0 != 0) {
                x0 = stack_58;
                x0 = sub_36bbd0(x0, *(void*)(x0 + 0x88));
                *(void*)(x25)[0] = x0; *(void*)(x25)[1] = x1;
            } else {
                x0 = stack_58;
            }
            *(void*)(x0 + 0x88) = x0;
        }
        sub_36c7b0();
        x0 = stack_58;
        x0 = *(void*)(x0 + 0x30);
        x0 = *(void*)(x0 + 0xd0);
        x1 = stack_8;
        x2 = stack_30;
        x2 = x1 - x2;
        stack_40 = x0;
        x27 = *(void*)(x0);
        x3 = *(void*)(x0 + 0x1228);
        x2 += x3;
        *(void*)(x0 + 0x1228) = x2;
        w2 = stack_24;
        if (w2 == 0) {
            stack_28 = x1;
            x3 = 0x1238;
            x0 += x3;
            sub_31a350(x0, 2, x1);
            x0 = stack_40;
            x1 = stack_28;
        }
        x2 = *(void*)(x0 + 0x1228);
        x3 = 0x1388;
        if (x2 > x3) {
            w3 = *(uint64_t*)0x6e55b0;
            if (((w3 >> 0) & 1) == 0) {
                x3 += 0xa20;
                while (true) {
                    __asm("ldaxr x4, [x3]");
                    x4 += x2;
                    __asm("stlxr w27, x4, [x3]");
                    if (x27 == 0) break;
                }
            } else {
                x3 += 0xa20;
                __asm("ldaddal x2, x4, [x3]");
                x4 += x2;
            }
            x0 += 0xe00;
            sub_319d10();
            x2 = stack_40;
            *(void*)(x2 + 0x1228) = xzr;
        }
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
}

