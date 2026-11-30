// sub_316400 at 0x316400, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_316400()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_31651c:
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        }
    }
label_316420:
    x4 = *(void*)(x0 + 0x18);
    if (x4 == 0) {
        stack_48 = x0;
        w4 = *(void*)(x0 + 0x28);
        if (x4 < x3 /* unsigned */) {
            w3 = *(void*)(x0 + 0x2c);
            x0 = sub_30e2d0(x3, xzr, *(void*)(x0 + 0x38));
            x3 = stack_48;
            *(void*)(x3 + 0x20) = x0;
            w4 = *(void*)(x3 + 0x2c);
            *(void*)(x3 + 0x28) = w4;
            x0 = x3;
        }
        x1 = *(void*)(x0 + 0x20);
        x26 = *(void*)(x0 + 8);
        if (x26 != 0) {
            (*x2)(*(void*)(x0 + 16), x1, *(void*)(x26));
            x0 = stack_48;
            x1 = stack_30;
        }
        x2 = *(void*)(x0 + 0x20);
        x3 = *(void*)(x0);
        x2 = x3 + x2;
        *(void*)(x0 + 0x20) = x2;
        w2 = *(void*)(x0 + 0x28);
        x3 = *(void*)(x0);
        x2 -= x3;
        *(void*)(x0 + 0x28) = w2;
        x2 = *(void*)(x0 + 0x30);
        x3 = *(void*)(x0);
        x2 = x3 + x2;
        *(void*)(x0 + 0x30) = x2;
        x0 = x1;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x2 = *(void*)(x4);
        *(void*)(x0 + 0x18) = x2;
        x2 = *(void*)(x0 + 0x30);
        x3 = *(void*)(x0);
        x2 = x3 + x2;
        *(void*)(x0 + 0x30) = x2;
        w2 = *(void*)(x0 + 0x40);
        if (((w2 >> 0) & 1) != 0) {
            stack_28 = x4;
            sub_36bf00(x4, *(void*)(x0));
            x4 = stack_28;
        }
        x0 = x4;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
    stack_40 = x30;
    stack_8 = x29;
    x3 = *(void*)(x0);
    if (x3 == 0) {
        sub_365130("", 0x17);
        goto label_31651c;
    }
    goto label_316420;
}

