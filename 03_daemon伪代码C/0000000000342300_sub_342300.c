// sub_342300 at 0x342300, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_342300()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_3425a8:
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        }
    }
label_34241c:
    x1 = stack_58;
    x2 = 0x1270;
    sub_31e8e0(x1 + x2);
    x1 = stack_58;
    x0 = x1 + 0x9c8;
    sub_363920(x0, 0x400);
    x1 = 0x80;
    x2 = stack_58;
    x27 = x2 + 0x9b8;
    *(void*)(x27)[0] = xzr; *(void*)(x27)[1] = x1;
    w1 = *(uint64_t*)0x6e6aa0;
    if (w1 != 0) {
        sub_36bbe0(x0, x1, x2, *(void*)(x2 + 0x9b0), *(void*)(x2 + 0x11d0));
        x5 = stack_30;
        *(void*)(x25) = x5;
        *(void*)(x25 + 8)[0] = x3; *(void*)(x25 + 8)[1] = x4;
    } else {
        x5 = stack_30;
    }
    *(void*)(x2 + 0x11d0) = xzr;
    x0 = x2 + 0x80;
    sub_363920(x0, 0x100, x2, x3, x4, x5);
    x2 = 0x20;
    x3 = stack_58;
    *(void*)(x3 + 0x70)[0] = xzr; *(void*)(x3 + 0x70)[1] = x2;
    w2 = *(uint64_t*)0x6e6aa0;
    if (w2 != 0) {
        x0 = sub_36bbd0(*(void*)(x3 + 0x68));
        x1 = stack_28;
        *(void*)(x25)[0] = x1; *(void*)(x25)[1] = x0;
    } else {
        x1 = stack_28;
    }
    x0 = &sub_342630;
    stack_38[0] = x0; stack_38[1] = x3;
    x0 = sp + 0x38;
    sub_3699f0(x0, x1);
    x0 = stack_58;
    x0 = *(void*)(x0 + 0x38);
    x1 = &sub_3425c0;
    stack_18[0] = x1; stack_18[1] = x0;
    x0 = sp + 0x18;
    sub_3699f0(x0);
    x0 = stack_58;
    *(void*)(x0 + 0x38) = xzr;
    sub_3418b0();
    x0 = stack_58;
    *(void*)(x0 + 0x1228) = xzr;
    x1 = *(uint64_t*)0x6bc448;
    x2 = *(void*)(x0 + 0x35b0);
    x1 += x2;
    *(uint64_t*)0x6bc448 = x1;
    *(void*)(x0 + 0x35b0) = xzr;
    x1 = *(void*)(x0 + 0x35e0);
    w2 = *(uint64_t*)0x6e65b0;
    if (((w2 >> 0) & 1) == 0) {
        x2 += 0x50;
        while (true) {
            __asm("ldaxr x3, [x2]");
            x3 += x1;
            __asm("stlxr w27, x3, [x2]");
            if (x27 == 0) break;
        }
    } else {
        x2 += 0x50;
        __asm("ldaddal x1, x3, [x2]");
        x3 += x1;
    }
    *(void*)(x0 + 0x35e0) = xzr;
    x1 = 0x35e8;
    x0 += x1;
    sub_336810();
    x1 = 4;
    x2 = stack_58;
    *(void*)(x2 + 4) = w1;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_50 = x30;
    stack_8 = x29;
    while (true) {
        x27 = x0 + 0x190;
        w2 = *(void*)(x27)[0]; w3 = *(void*)(x27)[1];
        if (w3 == w2) {
            break;
        } else {
            x2 = x3 - 1;
            *(void*)(x0 + 0x194) = w2;
            x3 = x0 + 0x198;
            x2 &= 0xff;
            x2 = *(void*)(x3 + (x2 << 3));
            x3 = *(uint64_t*)0x6be600;
            *(void*)(x2 + 0xa0) = x3;
            x3 = x2;
            *(uint64_t*)0x6be600 = x2;
            x2 = *(uint64_t*)0x6be608;
            if (x2 == 0) {
                *(uint64_t*)0x6be608 = x3;
            }
            x2 = *(uint64_t*)0x6be610;
            x2 += 1;
            *(uint64_t*)0x6be610 = w2;
            continue;
        }
        break;
    }
    x2 = *(void*)(x0 + 0x998);
    if (x2 != 0) {
        x3 = *(uint64_t*)0x6be600;
        *(void*)(x2 + 0xa0) = x3;
        x3 = x2;
        *(uint64_t*)0x6be600 = x2;
        x2 = *(uint64_t*)0x6be608;
        if (x2 == 0) {
            *(uint64_t*)0x6be608 = x3;
        }
        x2 = *(uint64_t*)0x6be610;
        x2 += 1;
        *(uint64_t*)0x6be610 = w2;
        *(void*)(x0 + 0x998) = xzr;
    }
    stack_58 = x0;
    x2 = *(void*)(x28 + 0x30);
    x2 = *(void*)(x2 + 0xd0);
    x3 = 0x3568;
    x27 = *(void*)(x2);
    sub_354610(x2 + x3, x0 + x3);
    w2 = *(uint64_t*)0x6e6600;
    if (w2 != 0) {
        sub_365130("", 0x1f);
        goto label_3425a8;
    }
    goto label_34241c;
}

