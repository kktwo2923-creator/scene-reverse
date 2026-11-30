// sub_5caa98 at 0x5caa98, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_5caa98()
{
    x0 = sub_5cb290();
    if (((w0 >> 31) & 1) != 0) {
        x0 = sub_5cb580();
        x8 = *(void*)(x0)[0]; x1 = *(void*)(x0)[1];
        return sub_5cb690(x8, x1, 1); /* tail call */
    } else {
        return x0;
    }
}

