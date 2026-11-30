// sub_333e00 at 0x333e00, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_333e00()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        x17 = sp - 0x40;
        if (x17 <= x16 /* unsigned */) {
            sub_369af0(x0, x1, x2, x30);
            continue;
        } else {
            break;
        }
        break;
    }
    stack_c0 = x30;
    stack_8 = x29;
    x4 = *(void*)(x26 + 8)[0]; x6 = *(void*)(x26 + 8)[1];
    x7 = *(void*)(x26 + 0x18);
    stack_b0 = x7;
    x8 = *(void*)(x4 + 0x28);
    if (x8 == 0) {
        x8 = xzr;
    } else {
        x8 = *(void*)(x8 + 8);
    }
    stack_a8 = x6;
    stack_a0 = x8;
    x0 = sp + 0x40;
    *(void*)(x0)[0] = xzr; *(void*)(x0)[1] = xzr;
    *(void*)(x0 + 16)[0] = xzr; *(void*)(x0 + 16)[1] = xzr;
    *(void*)(x0 + 0x20)[0] = xzr; *(void*)(x0 + 0x20)[1] = xzr;
    *(void*)(x0 + 0x30)[0] = xzr; *(void*)(x0 + 0x30)[1] = xzr;
    *(void*)(x0 + 0x40)[0] = xzr; *(void*)(x0 + 0x40)[1] = xzr;
    *(void*)(x0 + 0x50)[0] = xzr; *(void*)(x0 + 0x50)[1] = xzr;
    x1 = *(void*)(x6 + 0x30)[0]; x2 = *(void*)(x6 + 0x30)[1];
    sub_356850(x0, x1, x2, xzr, x4, xzr);
    while (true) {
        x4 = stack_50;
        if (x4 == 0) {
            goto label_333f0c;
        } else {
            x4 = stack_68;
            x5 = stack_a0;
            if (x5 == x4) {
                break;
            } else {
                x1 = stack_40[0]; x2 = stack_40[1];
                x0 = sub_333f30(stack_a8, x1, x2, stack_78);
                if (((w0 >> 0) & 1) == 0) {
                    sub_356da0(sp + 0x40);
                    continue;
                } else {
                    break;
                }
            }
        }
    }
    x0 = stack_60;
    x1 = stack_a8;
    *(void*)(x1 + 0x30) = x0;
    x0 = stack_68;
    w2 = *(uint64_t*)0x6e5aa0;
    if (w2 != 0) {
        x0 = sub_36bbd0(x0, x1, *(void*)(x1 + 0x28));
        *(void*)(x25)[0] = x0; *(void*)(x25)[1] = x2;
    }
    *(void*)(x1 + 0x28) = x0;
    x0 = stack_70;
    w2 = *(uint64_t*)0x6e5aa0;
    if (w2 != 0) {
        x0 = sub_36bbd0(x0, x1, *(void*)(x1 + 0x38));
        *(void*)(x25)[0] = x0; *(void*)(x25)[1] = x2;
    }
    *(void*)(x1 + 0x38) = x0;
    x0 = 1;
    x1 = stack_b0;
    *(void*)(x1) = w0;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_333f0c:
    x0 = stack_a8;
    *(void*)(x0 + 0x30) = xzr;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

