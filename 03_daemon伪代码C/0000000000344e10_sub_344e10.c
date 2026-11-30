// sub_344e10 at 0x344e10, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_344e10()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_20 = x30;
    stack_8 = x29;
    x2 = *(void*)(x0 + 0x170);
    if (x2 != 0) {
label_344e48:
        stack_28 = x0;
        x0 += 0x5a8;
        sub_30b2c0(x0, x0);
        x2 = *(uint64_t*)0x6bd5c0;
        x2 -= 1;
        *(uint64_t*)0x6bd5c0 = w2;
        x0 = stack_28;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x2 = *(void*)(x0 + 0x178);
        if (x2 != 0) {
            goto label_344e48;
        } else {
            x0 = xzr;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        }
    }
}

