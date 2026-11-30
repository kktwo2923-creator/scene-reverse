// sub_334930 at 0x334930, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_334930()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            sub_369af0(x0, x1, x2, x30);
            continue;
        } else {
            break;
        }
        break;
    }
    stack_60 = x30;
    stack_8 = x29;
    x0 = *(void*)(x26 + 0x18)[0]; x1 = *(void*)(x26 + 0x18)[1];
    stack_38 = x1;
    stack_48 = x0;
    x0 = *(void*)(x26 + 8)[0]; x1 = *(void*)(x26 + 8)[1];
    stack_40 = x0;
    x0 = *(void*)(x26 + 0x28);
    x0 = sub_334a20(x0, x1);
    if (((w0 >> 0) & 1) == 0) {
        x0 = stack_40;
    } else {
        x0 = stack_40;
        if (x0 != 0) {
            w4 = *(uint64_t*)0x6e55b0;
            if (((w4 >> 0) & 1) == 0) {
                x4 = -1;
                x5 += 0x618;
                while (true) {
                    __asm("ldaxr w6, [x5]");
                    x6 += x4;
                    __asm("stlxr w27, w6, [x5]");
                    if (x27 == 0) break;
                }
            } else {
                x4 = -1;
                x5 += 0x618;
                __asm("ldaddal w4, w6, [x5]");
                x6 += x4;
            }
        }
    }
    x4 = *(void*)(x0)[0]; x5 = *(void*)(x0)[1];
    x6 += 0xc40;
    if (x4 != x6) {
        x4 = xzr;
    } else {
        x4 = *(void*)(x5 + 16);
    }
    x0 = sub_334b50(stack_48, stack_38, stack_30, x4);
    x4 = stack_50;
    *(void*)(x4) = w0;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

