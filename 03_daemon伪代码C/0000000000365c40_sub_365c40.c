// sub_365c40 at 0x365c40, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_365c40()
{
    stack_30 = x30;
    stack_8 = x29;
    x1 = *(void*)(x28 + 0x30);
    stack_18 = x1;
    x27 = *(void*)(x1);
    x0 = x1 + 0x538;
    stack_20 = x0;
    while (true) {
        x27 = x1 + 0x658;
        w2 = *(void*)(x27)[0]; w3 = *(void*)(x27)[1];
        if (w3 <= w2 /* unsigned */) {
            x2 = *(void*)(x1 + 0x108);
            x2 += 1;
            sub_302dc0(x0, x1, w2);
            x1 = stack_18;
            x2 = *(void*)(x1 + 0x108);
            x2 -= 1;
            *(void*)(x1 + 0x108) = w2;
            x0 = stack_20;
            continue;
        } else {
            break;
        }
        break;
    }
    x3 = x2 + 1;
    *(void*)(x1 + 0x658) = w3;
    x1 += 0x538;
    x2 &= 0x1f;
    x0 = *(void*)(x1 + (x2 << 3));
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

