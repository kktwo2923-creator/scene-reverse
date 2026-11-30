// sub_35f6f0 at 0x35f6f0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_35f6f0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        x17 = sp - 16;
        if (x17 <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        } else {
            break;
        }
        break;
    }
    stack_90 = x30;
    stack_8 = x29;
    if (x0 != 0x21) {
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        if (x1 == 0) {
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            x0 = sp + 0x18;
            *(void*)(x0)[0] = xzr; *(void*)(x0)[1] = xzr;
            *(void*)(x0 + 16)[0] = xzr; *(void*)(x0 + 16)[1] = xzr;
            *(void*)(x0 + 0x20)[0] = xzr; *(void*)(x0 + 0x20)[1] = xzr;
            *(void*)(x0 + 0x30)[0] = xzr; *(void*)(x0 + 0x30)[1] = xzr;
            *(void*)(x0 + 0x40)[0] = xzr; *(void*)(x0 + 0x40)[1] = xzr;
            *(void*)(x0 + 0x50)[0] = xzr; *(void*)(x0 + 0x50)[1] = xzr;
            *(void*)(x0 + 0x60)[0] = xzr; *(void*)(x0 + 0x60)[1] = xzr;
            sub_35ee40();
            x1 += 0x9a0;
            x0 = sub_35f1e0(sp + 0x18);
            sub_35f2e0(sp + 0x18, x0);
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        }
    }
}

