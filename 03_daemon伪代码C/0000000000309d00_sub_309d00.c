// sub_309d00 at 0x309d00, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_309d00()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_309e64:
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        }
    }
    sub_309e80(x3, x0);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_60 = x30;
    stack_8 = x29;
    x3 = *(void*)(x28 + 0x30);
    x3 = *(void*)(x3 + 0xf0);
    if (w3 != 0) {
label_309e50:
        sub_365130("", 15);
        goto label_309e64;
    }
    x3 = *(uint64_t*)0x6a5888;
    x4 = *(void*)(x3)[0]; x5 = *(void*)(x3)[1];
    __asm("lsr x6, x4, #0x2");
    x6 += (x6 << 1);
    if (x5 >= x6 /* unsigned */) {
        stack_68 = x0;
        stack_38 = x3;
        x3 = x4 + x4;
        x3 += 2;
        __asm("lsl x0, x3, #0x3");
        x0 = sub_362fc0(x0, xzr, 1);
        stack_40 = x0;
        x3 = stack_38;
        x4 = *(void*)(x3);
        x4 += x4;
        *(void*)(x0) = x4;
        x4 = &sub_36d1b0;
        stack_48[0] = x4; stack_48[1] = x0;
        x4 = *(uint64_t*)0x6a5888;
        stack_30 = x4;
        x1 = xzr;
        while (true) {
            x2 = *(void*)(x4);
            if (x1 >= x2 /* unsigned */) {
                break;
            } else {
                x2 = x4 + 16;
                x2 = *(void*)(x2 + (x1 << 3));
                if (x2 != 0) {
                    stack_28 = x1;
                    x26 = sp + 0x48;
                    (*x1)(x2, stack_48);
                    x0 = stack_40;
                    x1 = stack_28;
                    x3 = stack_38;
                    x4 = stack_30;
                }
                x1 += 1;
                continue;
            }
            break;
        }
        x2 = *(void*)(x0 + 8);
        x3 = *(void*)(x3 + 8);
        if (x3 != x2) {
            sub_365130("", 0x27);
            goto label_309e50;
        } else {
            w2 = *(uint64_t*)0x6e5aa0;
            if (((w2 >> 0) & 1) != 0) {
                x0 += 0x888;
                sub_362490(x0, x0);
                x0 = stack_40;
            }
            x2 += 0x888;
            *(uint64_t*)0x6a5888 = x0;
            x3 = *(uint64_t*)0x6a5888;
            x0 = stack_68;
        }
    }
    sub_309e80(x3, x0);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

