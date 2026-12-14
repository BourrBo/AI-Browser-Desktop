// tolower @ 14003ba24

/* Library Function - Single Match
    tolower
   
   Library: Visual Studio 2019 Release */

int __cdecl tolower(int _C)

{
  if (DAT_140073fa4 == 0) {
    if (_C - 0x41U < 0x1a) {
      _C = _C + 0x20;
    }
  }
  else {
    _C = FUN_14003b8f0(_C,(__crt_locale_pointers *)0x0);
  }
  return _C;
}

