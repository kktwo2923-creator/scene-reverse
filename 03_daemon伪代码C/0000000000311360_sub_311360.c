// sub_311360 at 0x311360, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_311360()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            sub_369b70(x0, x1, x2, x30);
            continue;
        } else {
            break;
        }
        break;
    }
    stack_20 = x30;
    stack_8 = x29;
    w2 = *(uint64_t*)0x6bcab0;
    w3 = *(uint64_t*)0x6bcaa0;
    if (w3 != w2) {
label_3113f8:
        sub_365130("LINUX_KERNEL_VERSIONrecursion on type %sload relocations: %wrelocation to %q: %wmap %s: missing typezero-length .kconfig...", 0x13);
label_311408:
        x0 += 1;
label_31140c:
        if (x0 < x3) {
            x4 = x2 + (x0 << 2);
            w4 = *(void*)(x4);
            if (w4 == 0) {
                goto label_311408;
            }
        }
        if (/* Ge */ flags) {
            x0 = xzr;
        } else {
            x0 = 1;
        }
    } else {
        x2 += 0x820;
        x2 = *(uint64_t*)0x6bc820;
        if (x2 != 0) {
            x0 = 1;
        } else {
            x2 += 0xa98;
            w2 = *(uint64_t*)0x6bca98;
            x3 += 0xa9c;
            w3 = *(uint64_t*)0x6bca9c;
            if (w3 > w2 /* unsigned */) {
                x0 = 1;
            } else {
                x27 += 0x9d8;
                x2 = *(void*)(x27)[0]; x3 = *(void*)(x27)[1];
                x0 = xzr;
                goto label_31140c;
            }
        }
    }
    if (((w0 >> 0) & 1) != 0) {
        goto label_3113f8;
    }
    *(uint64_t*)0x6e65b3 = wzr;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

