// sub_32e260 at 0x32e260, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int32_t sub_32e260()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_32e328:
            sub_369b70(w0, x1, x2, x30);
            w0 = stack_8;
            continue;
        }
    }
label_32e284:
    stack_20 = x1;
    x2 += 0xb10;
    x2 = *(uint64_t*)0x6b9b10;
    while (true) {
        if (x2 != 0) {
            stack_18 = x2;
            w0 = sub_32dc50(x2);
            x1 = x0 + 0x20;
            x2 = stack_20;
            x1 += (x2 << 5);
            x3 = *(void*)(x0);
            x4 = *(void*)(x1);
            x3 = x4 + x3;
            *(void*)(x0) = x3;
            x3 = *(void*)(x0 + 8);
            x4 = *(void*)(x1 + 8);
            x3 = x4 + x3;
            *(void*)(x0 + 8) = x3;
            x3 = *(void*)(x0 + 16);
            x4 = *(void*)(x1 + 16);
            x3 = x4 + x3;
            *(void*)(x0 + 16) = x3;
            x3 = *(void*)(x0 + 0x18);
            x4 = *(void*)(x1 + 0x18);
            x3 += x4;
            *(void*)(x0 + 0x18) = x3;
            *(void*)(x1)[0] = xzr; *(void*)(x1)[1] = xzr;
            *(void*)(x1 + 16)[0] = xzr; *(void*)(x1 + 16)[1] = xzr;
            x1 = stack_18;
            x1 = *(void*)(x1 + 8);
            x2 = x1;
            x1 = stack_20;
            continue;
        } else {
            break;
        }
        break;
    }
    x29 = stack_8;
    x30 = stack_0;
    return w0;
    stack_30 = x30;
    stack_8 = x29;
    w1 = w0;
    if (x1 >= 3 /* unsigned */) {
        sub_36bea0();
        goto label_32e328;
    }
    goto label_32e284;
}

