// FUN_14003c584 @ 14003c584

wchar_t * FUN_14003c584(wchar_t *param_1)

{
  errno_t eVar1;
  wchar_t *_Dst;
  longlong lVar2;
  rsize_t _SizeInWords;
  longlong lVar3;
  
  if (param_1 != (wchar_t *)0x0) {
    lVar2 = -1;
    do {
      lVar3 = lVar2;
      lVar2 = lVar3 + 1;
    } while (param_1[lVar2] != L'\0');
    _SizeInWords = lVar3 + 2;
    _Dst = _malloc_base(_SizeInWords * 2);
    if (_Dst != (wchar_t *)0x0) {
      eVar1 = wcscpy_s(_Dst,_SizeInWords,param_1);
      if (eVar1 == 0) {
        return _Dst;
      }
                    /* WARNING: Subroutine does not return */
      _invoke_watson((wchar_t *)0x0,(wchar_t *)0x0,(wchar_t *)0x0,0,0);
    }
  }
  return (wchar_t *)0x0;
}

