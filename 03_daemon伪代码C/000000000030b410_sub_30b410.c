// sub_30b410 at 0x30b410, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_30b410()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_30b4d8:
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        }
    }
label_30b438:
    stack_48 = x0;
    stack_30 = x28;
    x3 = *(uint64_t*)0x6a6878;
    x3 = *(void*)(x3);
    x3 = 0x989680;
    x4 = -1;
    __asm("csel x2, x3, x4, ne");
    stack_28 = x2;
    while (true) {
        w3 = *(void*)(x0);
        if (w3 != 0) {
            break;
        } else {
            x3 = stack_30;
            x3 = *(void*)(x3 + 0x30);
            x4 = 1;
            sub_332150(x0, xzr, x2, x3, w4);
            x3 = *(uint64_t*)0x6a6878;
            x3 = *(void*)(x3);
            if (x3 != 0) {
                stack_8[0] = x3; stack_8[1] = xzr;
                sub_36b920();
            }
            x3 = stack_30;
            x4 = *(void*)(x3 + 0x30);
            *(void*)(x4 + 0x115) = wzr;
            x0 = stack_48;
            x2 = stack_28;
            continue;
        }
        break;
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_40 = x30;
    stack_8 = x29;
    x3 = *(void*)(x28 + 0x30);
    x3 = *(void*)(x3);
    if (x28 != x3) {
        sub_365130("ad CO-RE relocationLINUX_KERNEL_VERSIONrecursion on type %sload relocations: %wrelocation to %q: %wmap %s: missing typez...", 0x13);
        goto label_30b4d8;
    }
    goto label_30b438;
}

