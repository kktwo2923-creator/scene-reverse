// sub_5ca804 at 0x5ca804, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_5ca804()
{
    stack_10 = x19;
    x19 += 0x4e4;
    sub_5cb620(x19);
    w8 = 1;
    x9 += 0x4e0;
    x0 += 0x50c;
    *(uint64_t*)0x6e54e0 = w8;
    sub_5cb650();
    x19 = stack_10;
    return sub_5cb640(x19); /* tail call */
}

