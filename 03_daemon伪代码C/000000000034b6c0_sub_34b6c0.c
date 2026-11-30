// sub_34b6c0 at 0x34b6c0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_34b6c0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        } else {
            break;
        }
        break;
    }
    stack_30 = x30;
    stack_8 = x29;
    w4 = *(void*)(x0 + 0xb1);
    if (((w4 >> 0) & 1) != 0) {
label_34b6fc:
        x4 = x0 + 0x90;
        w4 = *(void*)(x4);
        x4 &= -0x1001;
        if (w4 == 2) {
            stack_40 = x1;
            x4 = *(void*)(x1 + 8);
            x3 = *(void*)(x4 + 0x1a8)[0]; x2 = *(void*)(x4 + 0x1a8)[1];
            x0 = sub_3362c0(x0, *(void*)(x4 + 0x1b8));
            if (((w0 >> 0) & 1) != 0) {
                x3 = &sub_36c320;
                sub_34b390(stack_40, x3, x1);
            }
            x0 = stack_38;
        }
    } else {
        x4 = *(void*)(x0 + 0x30);
        x4 = *(void*)(x4 + 0xd0);
        if (x4 != 0) {
            x27 = *(void*)(x4);
            x27 = x4 + 0x3000;
            w4 = *(void*)(x27 + 0x5d0);
            if (((w4 >> 0) & 1) != 0) {
                goto label_34b6fc;
            }
        }
    }
    x1 = *(void*)(x0 + 0x30);
    x27 = *(void*)(x1);
    x1 += 0x390;
    w2 = *(uint64_t*)0x6e55b0;
    if (((w2 >> 0) & 1) == 0) {
        x2 = 1;
        while (true) {
            __asm("ldaxr w3, [x1]");
            x3 += x2;
            __asm("stlxr w27, w3, [x1]");
            if (x27 == 0) break;
        }
    } else {
        x2 = 1;
        __asm("ldaddal w2, w3, [x1]");
        x3 += x2;
    }
    x0 = *(void*)(x0 + 0x30);
    x27 = *(void*)(x0);
    x0 += 0x394;
    *(void*)(x0) = wzr;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

